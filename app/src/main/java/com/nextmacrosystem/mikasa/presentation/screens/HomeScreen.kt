package com.nextmacrosystem.mikasa.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nextmacrosystem.mikasa.R
import com.nextmacrosystem.mikasa.presentation.components.CategoryCard
import com.nextmacrosystem.mikasa.presentation.navigation.Screen
import kotlinx.coroutines.delay

data class Category(
    val title: String,
    val imageRes: Int,
    val onClick: () -> Unit,
    val contentDescription: String
)

@Composable
fun HomeScreen(onNavigateToNewScreen: (Screen) -> Unit) {
    val categories = listOf(
        Category(
            title = "Decoración de interiores",
            imageRes = R.drawable.interior_decoration,
            onClick = { onNavigateToNewScreen(Screen.InteriorDecoration) },
            contentDescription = "Navegar a decoración de interiores"
        ),
        Category(
            title = "Decoración de exteriores",
            imageRes = R.drawable.exterior_decoration,
            onClick = {},
            contentDescription = "Navegar a decoración de exteriores"
        ),
        Category(
            title = "Planifica la construcción",
            imageRes = R.drawable.construction_planning,
            onClick = {},
            contentDescription = "Navegar a planificación de construcción"
        )
    )

    val visibleCards = remember { mutableStateListOf<Boolean>().apply { repeat(categories.size) { add(false) } } }

    LaunchedEffect(Unit) {
        categories.forEachIndexed { index, _ ->
            delay(200L * index)
            visibleCards[index] = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        Image(modifier = Modifier.fillMaxSize(), painter =
            painterResource(R.drawable.background),
            contentDescription = "Imagen de fondo de la aplicación Mi Kasa",
            contentScale = ContentScale.Fit
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .animateContentSize(animationSpec = tween(durationMillis = 500))
        ) {
            // Header con gradiente sutil
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f),
                                MaterialTheme.colorScheme.surfaceVariant
                            )
                        )
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .align(Alignment.CenterEnd),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surface,
                        shadowElevation = 4.dp
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Icono de inicio",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Mi Kasa",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 20.dp)
                    .animateContentSize(animationSpec = tween(durationMillis = 500))
            ) {
                Text(
                    text = "¿Qué quieres diseñar hoy?",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                categories.forEachIndexed { index, category ->
                    AnimatedVisibility(
                        visible = visibleCards[index],
                        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(animationSpec = tween(600)),
                        exit = fadeOut() + scaleOut()
                    ) {
                        Column {
                            CategoryCard(
                                title = category.title,
                                imageRes = category.imageRes,
                            ) {
                                category.onClick()
                            }

                            if (index < categories.size - 1) {
                                Spacer(modifier = Modifier.height(20.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
