package com.example.happymeal

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.happymeal.api.RetrofitInstance
import com.example.happymeal.data.DataSource
import com.example.happymeal.model.MealCategory
import com.example.happymeal.model.MealViewModel
import com.example.happymeal.ui.CategoryRow
import com.example.happymeal.ui.MealsHomeScreen
import com.example.happymeal.ui.theme.HappyMealTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        getCategories()

        setContent {
            HappyMealTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: MealViewModel = viewModel()
                    MealsHomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }

    private fun getCategories() {
        lifecycleScope.launch {

            try {

                val response = RetrofitInstance.api.getMealCategories()

                if (response.isSuccessful) {

                    response.body()?.categories?.forEach {

                        Log.d("CATEGORY", it.strCategory)
                        Log.d("IMAGE", it.strCategoryThumb)

                    }

                } else {
                    Log.e("API_ERROR", response.message())

                }
            } catch (e: Exception) {
                Log.e("EXCEPTION", e.message.toString())
            }
        }
    }
}
