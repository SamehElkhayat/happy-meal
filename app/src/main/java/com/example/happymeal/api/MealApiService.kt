package com.example.happymeal.api

import com.example.happymeal.data.CategoriesResponse
import retrofit2.Response
import retrofit2.http.GET

interface MealApiService {
    @GET("categories.php")
    suspend fun getMealCategories(): Response<CategoriesResponse>
}
