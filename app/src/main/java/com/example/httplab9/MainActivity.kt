package com.example.httplab9

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import java.io.IOException

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etId = findViewById<EditText>(R.id.etId)
        val btnLoad = findViewById<Button>(R.id.btnLoad)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val tvTime = findViewById<TextView>(R.id.tvTime)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnLoad.setOnClickListener {
            val userId = etId.text.toString().trim().toIntOrNull()
            if (userId == null) {
                etId.error = "Введите корректный ID пользователя"
                return@setOnClickListener
            }
            if (userId !in 1..10) {
                etId.error = "ID должен быть от 1 до 10"
                return@setOnClickListener
            }

            lifecycleScope.launch {

            progressBar.visibility = View.VISIBLE
                btnLoad.isEnabled = false
                tvStatus.text = "Загрузка..."
                tvTime.text = ""
                tvResult.text = ""
                val start = System.currentTimeMillis()

                try {
                    // suspend-метод Retrofit сам выполняется в фоновом потоке
                    val response = RetrofitClient.api.getCompletedTodos(userId)
                    val time = System.currentTimeMillis() - start

                    tvStatus.text = "Код ответа: ${response.code()} ${response.message()}"
                    tvTime.text = "Время: $time мс"

                    if (response.isSuccessful) {
                        val todos = response.body().orEmpty()
                        val sb = StringBuilder()
                        sb.append("Выполнено задач: ${todos.size}\n\n")
                        todos.forEachIndexed { index, todo ->
                            sb.append("${index + 1}. ${todo.title}\n")
                        }
                        tvResult.text = sb.toString()
                    } else {
                        tvResult.text = "Ошибка HTTP: ${response.code()} ${response.message()}"
                    }
                } catch (e: IOException) {
                    tvStatus.text = "Ошибка сети: ${e.message}"
                } catch (e: Exception) {
                    tvStatus.text = "Ошибка: ${e.message}"
                } finally {
                    progressBar.visibility = View.GONE
                    btnLoad.isEnabled = true
                }
            }
        }
    }
}
