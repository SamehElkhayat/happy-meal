package com.example.happymeal.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.happymeal.api.MealRepository
import com.example.happymeal.api.RetrofitInstance
import kotlinx.coroutines.launch

class MealViewModel: ViewModel() {
    private val repository =
        MealRepository(RetrofitInstance.api)

    var categories by mutableStateOf<List<MealCategory>>(emptyList())
        private set

    var meals by mutableStateOf<List<Meal>>(emptyList())
        private set

    var selectedCategory by mutableStateOf("")
        private set

    init {

        getCategories()

    }
    private fun getCategories() {

        viewModelScope.launch {

            try {

                val response =
                    repository.getCategories()

                if(response.isSuccessful) {


                    categories =
                        response.body()?.categories ?: emptyList()

                    if (categories.isNotEmpty()) {

                        selectCategory(
                            categories.first().strCategory
                        )
                    }
                }


            } catch (e: Exception) {

            e.printStackTrace()

        }
    }
}

    fun selectCategory(category: String) {

        selectedCategory = category

        viewModelScope.launch {
            try {

                val response =
                    repository.getMealsByCategory(category)

                if (response.isSuccessful) {

                    meals =
                        response.body()?.meals ?: emptyList()
                }

            } catch (e: Exception) {
                e.printStackTrace()

            }
        }
    }


}