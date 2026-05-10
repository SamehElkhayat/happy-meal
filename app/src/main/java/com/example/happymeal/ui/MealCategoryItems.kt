package com.example.happymeal.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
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
import com.example.happymeal.data.DataSource
import com.example.happymeal.model.MealCategory
import com.example.happymeal.ui.theme.HappyMealTheme


@Composable
fun CategoryRow(modifier: Modifier = Modifier) {
    val mealCategories = DataSource().getMealCategories()
    LazyRow(
        modifier = modifier
    ) {
        items(mealCategories.size) {
            MealCategoryListItem(mealCategories[it])


        }
    }

}
@Composable
fun MealCategoryListItem(
    mealCategory: MealCategory,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(90.dp)
    ){
        Text(
            text = mealCategory.strCategoryThumb,
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(Color.Green),
            fontSize = 10.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Text(
            text = mealCategory.strCategory
        )

    }
}



@Preview(showBackground = true)
@Composable
fun CategoryRowPreview() {
    HappyMealTheme {
        CategoryRow()

    }
}