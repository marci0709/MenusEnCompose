package com.example.menusencompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Estructura común de las vistas de la barra inferior
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleScreen(title: String, icon: ImageVector, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(96.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(text = title, style = MaterialTheme.typography.headlineMedium)
        }
    }
}

// Vista 1: botón Destacados
@Composable
fun DestacadosScreen(navController: NavController) {
    SimpleScreen("Destacados", Icons.Filled.Star, navController)
}

// Vista 2: botón Favoritos
@Composable
fun FavoritosScreen(navController: NavController) {
    SimpleScreen("Favoritos", Icons.Filled.Favorite, navController)
}

// Vista 3: botón Notificaciones
@Composable
fun NotificacionesScreen(navController: NavController) {
    SimpleScreen("Notificaciones", Icons.Filled.Notifications, navController)
}

// Vista 4: botón Ajustes
@Composable
fun AjustesScreen(navController: NavController) {
    SimpleScreen("Ajustes", Icons.Filled.Settings, navController)
}