package com.example.triviamaster.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.triviamaster.controller.QuizController
import com.example.triviamaster.model.Difficulty

/**
 * [MVC - VIEW]
 */
data class Category(val name: String, val icon: ImageVector, val color: Color)

val categories = listOf(
    Category("Historia", Icons.Default.History, Color(0xFFFFC107)),
    Category("Ciencia", Icons.Default.Science, Color(0xFF2196F3)),
    Category("Literatura", Icons.Default.MenuBook, Color(0xFF4CAF50)),
    Category("Deportes", Icons.Default.EmojiEvents, Color(0xFFFF9800))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(controller: QuizController, onCategorySelected: (String, Difficulty?) -> Unit) {
    var selectedDifficulty by remember { mutableStateOf<Difficulty?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Trivia Master", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Selecciona dificultad",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // [MVC - VIEW] Difficulty selector (Filter chips)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                FilterChip(
                    selected = selectedDifficulty == null,
                    onClick = { selectedDifficulty = null },
                    label = { Text("Todas") }
                )
                FilterChip(
                    selected = selectedDifficulty == Difficulty.EASY,
                    onClick = { selectedDifficulty = Difficulty.EASY },
                    label = { Text("Fácil") }
                )
                FilterChip(
                    selected = selectedDifficulty == Difficulty.MEDIUM,
                    onClick = { selectedDifficulty = Difficulty.MEDIUM },
                    label = { Text("Media") }
                )
                FilterChip(
                    selected = selectedDifficulty == Difficulty.HARD,
                    onClick = { selectedDifficulty = Difficulty.HARD },
                    label = { Text("Difícil") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Selecciona una categoría",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categories) { category ->
                    val remaining = controller.getRemainingCount(category.name)
                    CategoryCard(category, remaining) {
                        onCategorySelected(category.name, selectedDifficulty)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { onCategorySelected("Aleatorio", selectedDifficulty) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(Icons.Default.Shuffle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Modo Aleatorio", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun CategoryCard(category: Category, remaining: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = category.color.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = category.color
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = category.color
            )
            // [MVC - VIEW] Remaining count text
            Text(
                text = "$remaining disponibles",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
