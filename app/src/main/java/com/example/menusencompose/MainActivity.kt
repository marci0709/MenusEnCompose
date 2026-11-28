package com.example.menusencompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.menusencompose.ui.theme.MenusEnComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MenusEnComposeTheme {
                AppNavigation()
            }
        }
    }
}

// Define las pantallas (rutas) de la app
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { CustomScaffold(navController) }
        composable("profile") { ProfileScreen(navController) }
        composable("destacados") { DestacadosScreen(navController) }
        composable("favoritos") { FavoritosScreen(navController) }
        composable("notificaciones") { NotificacionesScreen(navController) }
        composable("ajustes") { AjustesScreen(navController) }
    }
}

// Función Composable que crea un Scaffold personalizado
@Composable
fun CustomScaffold(navController: NavController) {
    Scaffold(
        // Barra superior
        topBar = { CustomTopBar(navController) },
        // Barra inferior
        bottomBar = { CustomBottomBar(navController) },
        // Botón flotante personalizado
        floatingActionButton = { CustomFAB() },
        // Contenido principal
        content = { padding ->
            CustomContent(padding)
        }
    )
}

// Barra superior
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavController) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = null)
            }
        },
        title = { Text(text = "Sample Title") },
        actions = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null
                )
            }
            // Botón de cuenta: navega a la vista de perfil
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(
                    imageVector = Icons.Outlined.AccountCircle,
                    contentDescription = "Perfil"
                )
            }
        }
    )
}

// Barra inferior: cada botón navega a su propia vista
@Composable
fun CustomBottomBar(navController: NavController) {
    BottomAppBar {
        IconButton(
            onClick = { navController.navigate("destacados") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Star, contentDescription = "Destacados")
        }
        IconButton(
            onClick = { navController.navigate("favoritos") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = "Favoritos")
        }
        IconButton(
            onClick = { navController.navigate("notificaciones") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Notifications, contentDescription = "Notificaciones")
        }
        IconButton(
            onClick = { navController.navigate("ajustes") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Settings, contentDescription = "Ajustes")
        }
    }
}

// Botón flotante
@Composable
fun CustomFAB() {
    FloatingActionButton(
        // Acción al hacer clic en el botón (sin definir todavía)
        onClick = { /*TODO*/ }
    ) {
        Text(
            fontSize = 24.sp, // Tamaño de fuente del texto del botón
            text = "+"        // Texto del botón
        )
    }
}

// Contenido principal
@Composable
fun CustomContent(padding: PaddingValues) {
    Column(
        // Modificadores de estilo de la columna
        modifier = Modifier
            // Ocupar todo el espacio disponible
            .fillMaxSize()
            .padding(padding),
        // Contenido de la aplicación
        content = {
            Text(text = "My app content")
        }
    )
}

@Preview(showBackground = true)
@Composable
fun CustomScaffoldPreview() {
    MenusEnComposeTheme {
        CustomScaffold(navController = rememberNavController())
    }
}