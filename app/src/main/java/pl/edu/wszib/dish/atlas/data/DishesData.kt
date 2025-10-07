package pl.edu.wszib.dish.atlas.data

import pl.edu.wszib.dish.atlas.R

val dishes = listOf(
    Dish(
        id = 1,
        name = "Pizza Margherita",
        description = "Klasyczna włoska pizza z sosem pomidorowym, mozzarella i świeżą bazylią. Symbol włoskiej kuchni.",
        countryOfOrigin = "Włochy",
        mainIngredients = "Ciasto, sos pomidorowy, mozzarella, bazylia",
        imageResId = R.drawable.pizza
    ),
    Dish(
        id = 2,
        name = "Sushi",
        description = "Japońska potrawa składająca się z gotowanego ryżu zaprawionego octem ryżowym oraz różnych dodatków. Popularne na całym świecie.",
        countryOfOrigin = "Japonia",
        mainIngredients = "Ryż, surowa ryba, wodorosty nori",
        imageResId = R.drawable.sushi
    ),
    Dish(
        id = 3,
        name = "Pierogi ruskie",
        description = "Tradycyjne polskie pierogi z farszem z ziemniaków, białego sera i cebuli. Podawane często ze śmietaną.",
        countryOfOrigin = "Polska",
        mainIngredients = "Mąka, ziemniaki, twaróg, cebula",
        imageResId = R.drawable.pierogi
    )
)