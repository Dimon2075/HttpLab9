package com.example.httplab9

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("todos")
    suspend fun getCompletedTodos(
        @Query("userId") userId: Int,
        @Query("completed") completed: Boolean = true
    ): Response<List<Todo>>
}
