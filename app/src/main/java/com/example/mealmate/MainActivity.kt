
package com.example.mealmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF29966F)
private val Mint = Color(0xFFE5F3E9)
private val Cream = Color(0xFFFFF8EB)
private val Peach = Color(0xFFFFB36B)
private val Dark = Color(0xFF26382F)

data class Recipe(
    val name: String,
    val category: String,
    val time: Int,
    val calories: Int,
    val cost: Int,
    val ingredients: List<String>,
    val instructions: String
)

val recipes = listOf(
    Recipe(
        "Veggie Power Bowl", "Vegetarian", 20, 320, 80,
        listOf("Rice", "Carrot", "Cucumber", "Paneer"),
        "1. Cook the rice.\n2. Chop the vegetables.\n3. Cook the paneer.\n4. Combine everything in a bowl."
    ),
    Recipe(
        "Banana Oats", "Breakfast", 10, 250, 40,
        listOf("Oats", "Banana", "Milk", "Honey"),
        "1. Heat the milk.\n2. Add oats.\n3. Slice the banana.\n4. Mix and serve."
    ),
    Recipe(
        "Paneer Wrap", "Vegetarian", 15, 380, 70,
        listOf("Paneer", "Roti", "Onion", "Tomato"),
        "1. Cook the paneer.\n2. Chop the vegetables.\n3. Place everything inside a roti.\n4. Roll and serve."
    ),
    Recipe(
        "Fruit Yogurt Bowl", "Healthy", 5, 180, 50,
        listOf("Yogurt", "Apple", "Banana", "Nuts"),
        "1. Add yogurt to a bowl.\n2. Cut the fruits.\n3. Add nuts.\n4. Mix and enjoy."
    ),
    Recipe(
        "Masala Egg Toast", "Non-Vegetarian", 12, 290, 45,
        listOf("Egg", "Bread", "Onion", "Pepper"),
        "1. Beat the egg.\n2. Add chopped onion and pepper.\n3. Cook the egg.\n4. Serve with toasted bread."
    ),
    Recipe(
        "Chickpea Salad", "Healthy", 15, 270, 55,
        listOf("Chickpeas", "Tomato", "Cucumber", "Lemon"),
        "1. Cook or drain the chickpeas.\n2. Chop vegetables.\n3. Mix everything.\n4. Add lemon juice."
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Green,
                    background = Cream,
                    surface = Color.White
                )
            ) {
                MealMateApp()
            }
        }
    }
}

@Composable
fun MealMateApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }

    val favourites = remember { mutableStateListOf<String>() }
    val pantry = remember { mutableStateListOf<String>() }
    val shopping = remember { mutableStateListOf<String>() }
    val purchased = remember { mutableStateListOf<String>() }

    val mealPlan = remember {
        mutableStateMapOf<String, String>()
    }

    val tabs = listOf(
        "Home", "Planner", "Recipes", "Pantry", "Shopping"
    )

    Scaffold(
        containerColor = Cream,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                tabs.forEachIndexed { index, name ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = {
                            selectedTab = index
                            search = ""
                        },
                        icon = {
                            Text(
                                listOf("🏠", "📅", "🍲", "🥬", "🛒")[index],
                                fontSize = 20.sp
                            )
                        },
                        label = { Text(name) }
                    )
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> HomeScreen(
                    mealPlan = mealPlan,
                    onNavigate = { selectedTab = it }
                )

                1 -> PlannerScreen(mealPlan)

                2 -> RecipeScreen(
                    search = search,
                    onSearch = { search = it },
                    favourites = favourites,
                    onFavourite = { name ->
                        if (name in favourites)
                            favourites.remove(name)
                        else
                            favourites.add(name)
                    },
                    onAddIngredients = { ingredients ->
                        ingredients.forEach {
                            if (it !in shopping) shopping.add(it)
                        }
                    }
                )

                3 -> PantryScreen(pantry)

                4 -> ShoppingScreen(
                    shopping = shopping,
                    purchased = purchased
                )
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String) {
    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Text(
            title,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Dark
        )
        Text(
            subtitle,
            color = Color.Gray,
            fontSize = 14.sp
        )
    }
}

@Composable
fun HomeScreen(
    mealPlan: Map<String, String>,
    onNavigate: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        item {
            Text("MEALMATE 🥑", color = Green, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("Good morning!", fontSize = 29.sp, fontWeight = FontWeight.Bold, color = Dark)
            Text("What delicious things are we planning today?", color = Color.Gray)
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Mint),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("YOUR FOOD JOURNEY", color = Green, fontWeight = FontWeight.Bold)
                    Text("Eat better, waste less.", fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text("Plan meals and make every ingredient count.")
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { onNavigate(1) }) {
                        Text("Plan My Meals  →")
                    }
                }
            }
        }

        item {
            Text("Today's Meals", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        }

        items(listOf("Breakfast", "Lunch", "Snacks", "Dinner")) { meal ->
            val planned = mealPlan["Monday_$meal"]
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        listOf("🍳", "🥗", "🍎", "🍲")[
                            listOf("Breakfast", "Lunch", "Snacks", "Dinner").indexOf(meal)
                        ],
                        fontSize = 27.sp
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(meal, fontWeight = FontWeight.Bold)
                        Text(planned ?: "No meal planned yet", color = Color.Gray)
                    }
                    Text("›", fontSize = 25.sp, color = Green)
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Peach.copy(alpha = 0.25f))
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("💡 FRIDGE RESCUE", fontWeight = FontWeight.Bold)
                    Text("Have leftover ingredients? Visit Pantry to explore what you can cook!")
                    TextButton(onClick = { onNavigate(3) }) {
                        Text("Open Pantry")
                    }
                }
            }
        }

        item {
            Button(
                onClick = { onNavigate(2) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Explore All Recipes")
            }
        }
    }
}

@Composable
fun PlannerScreen(mealPlan: MutableMap<String, String>) {
    val days = listOf(
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday", "Saturday", "Sunday"
    )
    val slots = listOf("Breakfast", "Lunch", "Snacks", "Dinner")

    Column(Modifier.fillMaxSize()) {
        Header("Weekly Planner 📅", "Your seven-day food schedule")

        Button(
            onClick = {
                days.forEach { day ->
                    slots.forEach { slot ->
                        mealPlan["${day}_$slot"] = recipes.random().name
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
        ) {
            Text("✨ Generate Smart Meal Plan")
        }

        LazyColumn(
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(days) { day ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(Modifier.padding(15.dp)) {
                        Text(day, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Green)

                        slots.forEach { slot ->
                            val key = "${day}_$slot"
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(slot, modifier = Modifier.weight(1f))
                                Text(
                                    mealPlan[key] ?: "Not planned",
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                                TextButton(
                                    onClick = {
                                        mealPlan[key] = recipes.random().name
                                    }
                                ) {
                                    Text("Change")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RecipeScreen(
    search: String,
    onSearch: (String) -> Unit,
    favourites: List<String>,
    onFavourite: (String) -> Unit,
    onAddIngredients: (List<String>) -> Unit
) {
    var selectedRecipe by remember { mutableStateOf<Recipe?>(null) }

    Column(Modifier.fillMaxSize()) {
        Header("Recipe Explorer 🍲", "Discover something delicious")

        OutlinedTextField(
            value = search,
            onValueChange = onSearch,
            label = { Text("Search recipes...") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )

        LazyColumn(
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val filtered = recipes.filter {
                it.name.contains(search, ignoreCase = true) ||
                        it.category.contains(search, ignoreCase = true)
            }

            items(filtered) { recipe ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedRecipe = recipe }
                ) {
                    Column(Modifier.padding(17.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(recipe.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text(recipe.category, color = Green)
                            }
                            TextButton(onClick = { onFavourite(recipe.name) }) {
                                Text(if (recipe.name in favourites) "❤️" else "🤍")
                            }
                        }

                        Text("⏱ ${recipe.time} min    🔥 ${recipe.calories} kcal")
                        Text("Estimated cost: ₹${recipe.cost}", color = Color.Gray)
                        TextButton(onClick = { selectedRecipe = recipe }) {
                            Text("View Recipe →")
                        }
                    }
                }
            }
        }
    }

    selectedRecipe?.let { recipe ->
        AlertDialog(
            onDismissRequest = { selectedRecipe = null },
            title = { Text(recipe.name) },
            text = {
                Column {
                    Text("Ingredients", fontWeight = FontWeight.Bold)
                    recipe.ingredients.forEach {
                        Text("• $it")
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Cooking Instructions", fontWeight = FontWeight.Bold)
                    Text(recipe.instructions)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onAddIngredients(recipe.ingredients)
                    selectedRecipe = null
                }) {
                    Text("Add to Shopping List")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedRecipe = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
fun PantryScreen(pantry: MutableList<String>) {
    var ingredient by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize()) {
        Header("My Pantry 🥬", "Know what you already have")

        Card(
            colors = CardDefaults.cardColors(containerColor = Mint),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(horizontal = 18.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Add an ingredient", fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = ingredient,
                    onValueChange = { ingredient = it },
                    label = { Text("Example: Tomatoes") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        if (ingredient.isNotBlank()) {
                            pantry.add(ingredient.trim())
                            ingredient = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("+ Add Ingredient")
                }
            }
        }

        Text(
            "Available Ingredients (${pantry.size})",
            modifier = Modifier.padding(18.dp),
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        if (pantry.isEmpty()) {
            Text(
                "Your pantry is empty. Start adding ingredients!",
                modifier = Modifier.padding(horizontal = 18.dp),
                color = Color.Gray
            )
        }

        LazyColumn {
            items(pantry.toList()) { item ->
                ListItem(
                    headlineContent = { Text(item) },
                    leadingContent = { Text("🥕") },
                    trailingContent = {
                        TextButton(onClick = { pantry.remove(item) }) {
                            Text("Remove")
                        }
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun ShoppingScreen(
    shopping: MutableList<String>,
    purchased: MutableList<String>
) {
    var item by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize()) {
        Header("Shopping List 🛒", "Everything you need in one place")

        Row(
            Modifier.padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = item,
                onValueChange = { item = it },
                label = { Text("Add grocery item") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (item.isNotBlank()) {
                    shopping.add(item.trim())
                    item = ""
                }
            }) {
                Text("Add")
            }
        }

        Text(
            "${purchased.size} / ${shopping.size} purchased",
            modifier = Modifier.padding(18.dp),
            color = Green,
            fontWeight = FontWeight.Bold
        )

        LazyColumn {
            items(shopping.toList()) { grocery ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (grocery in purchased)
                                purchased.remove(grocery)
                            else
                                purchased.add(grocery)
                        }
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = grocery in purchased,
                        onCheckedChange = {
                            if (it) purchased.add(grocery)
                            else purchased.remove(grocery)
                        }
                    )
                    Text(
                        grocery,
                        modifier = Modifier.weight(1f),
                        color = if (grocery in purchased) Color.Gray else Dark
                    )
                    TextButton(onClick = {
                        shopping.remove(grocery)
                        purchased.remove(grocery)
                    }) {
                        Text("Delete")
                    }
                }
                HorizontalDivider()
            }
        }
    }
}
