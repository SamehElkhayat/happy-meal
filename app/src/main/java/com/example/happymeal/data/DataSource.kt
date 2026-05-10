package com.example.happymeal.data

import com.example.happymeal.model.Meal
import com.example.happymeal.model.MealCategory

class DataSource {
    fun getMealCategories() = listOf(
        MealCategory("1","sweet", "sweetImg", "sweet description"),
        MealCategory("2","salty", "saltyImg", "salty description"),
        MealCategory("3","bitter", "bitterImg", "bitter description"),
        MealCategory("4","sour", "sourImg", "sour description"),
        MealCategory("5","spicy", "spicyImg", "spicy description"),
        MealCategory("6","sweet", "sweetImg", "sweet description"),
        MealCategory("7","salty", "saltyImg", "salty description"),
        MealCategory("8","bitter", "bitterImg", "bitter description"),
        MealCategory("9","sour", "sourImg", "sour description"),
        MealCategory("10","spicy", "spicyImg", "spicy description"),

    )

    fun getMeal() = listOf(
        Meal("1","sweet", "sweetImg", "sweet description"),
        Meal("2", "salty", "saltyImg", "salty description"),
        Meal("3","bitter", "bitterImg", "bitter description"),
        Meal("4","sour", "sourImg", "sour description"),
        Meal("5","spicy", "spicyImg", "spicy description"),
        Meal("6","sweet", "sweetImg", "sweet description"),
        Meal("7","salty", "saltyImg", "salty description"),
        Meal("8","bitter", "bitterImg", "bitter description"),
        Meal("9","sour", "sourImg", "sour description"),
        Meal("10","spicy", "spicyImg", "spicy description"),
        Meal("11","sweet", "sweetImg", "sweet description"),
        Meal("12","salty", "saltyImg", "salty description"),
        Meal("13","bitter", "bitterImg", "bitter description"),

    )


}