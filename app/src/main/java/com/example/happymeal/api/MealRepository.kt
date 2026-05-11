package com.example.happymeal.api

import com.example.happymeal.api.RetrofitInstance.api

class MealRepository(
    private val api: MealApiService
) {
    suspend fun getCategories() =
        api.getMealCategories()

    suspend fun getMealsByCategory(category: String) =
        api.getMealsByCategory(category)
}