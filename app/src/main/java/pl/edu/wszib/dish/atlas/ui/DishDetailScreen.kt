package pl.edu.wszib.dish.atlas.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import pl.edu.wszib.dish.atlas.data.dishes

@Composable
fun DishDetailScreen(dishId: Int, navController: NavController) {
    val dish = dishes.find { it.id == dishId } ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = dish.imageUrl,
            contentDescription = dish.name,
            modifier = Modifier.size(200.dp)
        )
        Text(text = dish.name, style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = dish.description)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Kraj pochodzenia: ${dish.countryOfOrigin}")
        Text(text = "Główne składniki: ${dish.mainIngredients}")
    }
}