package com.example.happymeal.ui

import android.R.attr.category
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.happymeal.data.DataSource
import com.example.happymeal.model.MealCategory
import com.example.happymeal.model.MealViewModel
import com.example.happymeal.ui.theme.HappyMealTheme


@Composable
fun CategoryRow(modifier: Modifier = Modifier, viewModel: MealViewModel = viewModel()) {
    LazyRow(
        modifier = modifier
    ) {
        items(viewModel.categories) { category ->

            val isSelected =
                viewModel.selectedCategory ==
                        category.strCategory

            MealCategoryListItem(category)


        }
    }

}
@Composable
fun MealCategoryListItem(
    mealCategory: MealCategory,
    viewModel: MealViewModel = viewModel(),
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,

        modifier = Modifier
            .width(90.dp)
            .clickable {

                viewModel.selectCategory(
                    mealCategory.strCategory
                )
            }
    ){
/*        Text(
            text = mealCategory.strCategoryThumb,
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(Color.Green),
            fontSize = 10.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )*/
        AsyncImage(
            model = mealCategory.strCategoryThumb,
            contentDescription = mealCategory.strCategory,
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = mealCategory.strCategory,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            maxLines = 1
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