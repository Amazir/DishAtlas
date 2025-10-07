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
    ),
    Dish(
        id = 4,
        name = "Tacos",
        description = "Meksykańskie danie z tortillą kukurydzianą wypełnione mięsem, warzywami i sosem. Ulubione na ulicznych stoiskach.",
        countryOfOrigin = "Meksyk",
        mainIngredients = "Tortilla, mięso, salsa, awokado",
        imageResId = R.drawable.tacos
    ),
    Dish(
        id = 5,
        name = "Chicken Curry",
        description = "Pikantne danie indyjskie z kurczakiem w kremowym sosie curry. Często podawane z ryżem lub chlebem naan.",
        countryOfOrigin = "Indie",
        mainIngredients = "Kurczak, curry, kokos, pomidory",
        imageResId = R.drawable.curry
    ),
    Dish(
        id = 6,
        name = "Pad Thai",
        description = "Tajska potrawa z smażonymi makaronem ryżowym, krewetkami i orzechami. Charakteryzuje się słodko-kwaśnym smakiem.",
        countryOfOrigin = "Tajlandia",
        mainIngredients = "Makaron ryżowy, krewetki, orzeszki ziemne, limonka",
        imageResId = R.drawable.pad_thai
    ),
    Dish(
        id = 7,
        name = "Paella",
        description = "Hiszpańskie danie z ryżem, owocami morza i szafranem. Tradycyjnie przygotowywane w specjalnej patelni.",
        countryOfOrigin = "Hiszpania",
        mainIngredients = "Ryż, owoce morza, szafran, papryka",
        imageResId = R.drawable.paella
    ),
    Dish(
        id = 8,
        name = "Falafel",
        description = "Bliskowschodnia przekąska z ciecierzycy w formie kulek, smażona i podawana z hummusem. Popularna w wegańskiej kuchni.",
        countryOfOrigin = "Bliski Wschód",
        mainIngredients = "Ciecierzyca, przyprawy, tahini",
        imageResId = R.drawable.falafel
    )
)