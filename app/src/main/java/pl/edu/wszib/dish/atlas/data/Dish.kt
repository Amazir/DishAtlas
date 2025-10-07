package pl.edu.wszib.dish.atlas.data

data class Dish(
    val id: Int,
    val name: String,
    val description: String,
    val countryOfOrigin: String, // np. "Włochy"
    val mainIngredients: String, // np. "Ciasto, sos pomidorowy, ser"
    val imageUrl: String // Możesz użyć linków lub zasobów drawable
)