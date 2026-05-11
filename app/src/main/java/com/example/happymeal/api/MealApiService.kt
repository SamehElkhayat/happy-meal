package com.example.happymeal.api

import com.example.happymeal.data.CategoriesResponse
import com.example.happymeal.data.MealsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET("categories.php")
    suspend fun getMealCategories(): Response<CategoriesResponse>

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): Response<MealsResponse>
}
