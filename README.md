# HttpLab9 — Работа с протоколом HTTP (Вариант 9)

Android-приложение на языке Kotlin для выполнения сетевых `GET`-запросов к публичному REST API **JSONPlaceholder** и отображения выполненных задач выбранного пользователя.

## Цель работы
Освоить выполнение асинхронных HTTP-запросов в Android с использованием библиотеки **Retrofit** и корутин Kotlin, научиться обрабатывать HTTP-статусы, сетевые исключения и отображать полученные данные в пользовательском интерфейсе.

## Стек технологий
* **Язык:** Kotlin
* **Сетевой клиент:** Retrofit 2 (`com.squareup.retrofit2:retrofit:2.11.0`)
* **Конвертер JSON:** Gson (`com.squareup.retrofit2:converter-gson:2.11.0`)
* **Асинхронность:** Kotlin Coroutines (`kotlinx-coroutines-android`, `lifecycle-runtime-ktx`)
* **UI:** Android Views (XML Layout)

## Реализованный функционал
* **Валидация ввода:** проверка на пустое поле и ограничение диапазона `userId` от `1` до `10` (согласно количеству пользователей в базе JSONPlaceholder).
* **Асинхронный `GET`-запрос:** обращение к эндпоинту `https://typicode.com{n}&completed=true` через `suspend`-функцию Retrofit без блокировки главного потока.
* **Индикация состояния:** отображение `ProgressBar` на время выполнения запроса, блокировка кнопки повторного нажатия, вывод кода и текста HTTP-статуса (`200 OK`) и времени выполнения запроса в миллисекундах.
* **Вывод результатов:** подсчёт количества выполненных задач пользователя и их нумерованный вывод.
* **Обработка ошибок:** перехват `IOException` (отсутствие сети/таймаут) и HTTP-ошибок (`4xx`/`5xx`).

## Структура проекта
```text
app/src/main/
├── AndroidManifest.xml                  # Разрешение android.permission.INTERNET
├── java/com/example/httplab9/
│   ├── MainActivity.kt                  # Логика UI, валидация и запуск корутины
│   ├── RetrofitClient.kt                # Singleton-клиент Retrofit с BASE_URL
│   ├── ApiService.kt                    # Интерфейс с @GET("todos") и @Query-параметрами
│   └── Todo.kt                          # Data-класс модели задачи
└── res/layout/
    └── activity_main.xml                # Разметка экрана (EditText, Button, ProgressBar, TextView)
```

## Скриншоты работы приложения

| Главный экран и ввод ID | Валидация некорректного ввода | Результат загрузки задач (`userId = 1`) |
| :---: | :---: | :---: |
| <img width="260" alt="Главный экран" src="https://github.com/user-attachments/assets/2b14ce4c-cf36-4d1a-932e-e72bfe15827f" /> | <img width="260" alt="Валидация ввода" src="https://github.com/user-attachments/assets/398f6a7f-84ab-492d-aad0-b89c359de7e3" /> | <img width="260" alt="Результат запроса" src="https://github.com/user-attachments/assets/d20e85a6-3477-4a39-b718-d954552f38f8" /> |


## Запуск проекта
1. Откройте проект в **Android Studio**.
2. Дождитесь завершения синхронизации **Gradle**.
3. Запустите приложение на эмуляторе или физическом устройстве с доступом в интернет (`minSdk 24+`).
