package cl.nexus.avian.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import cl.nexus.avian.presentation.components.PlaceholderScreen
import cl.nexus.avian.presentation.collection.CollectionScreen
import cl.nexus.avian.presentation.encyclopedia.EncyclopediaScreen
import cl.nexus.avian.presentation.species.SpeciesScreen
import cl.nexus.avian.presentation.home.HomeScreen
import cl.nexus.avian.presentation.identify.IdentifyScreen
import cl.nexus.avian.presentation.about.AboutScreen
import cl.nexus.avian.presentation.quiz.QuizScreen

enum class Dest(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Inicio", Icons.Filled.Home),
    Encyclopedia("encyclopedia", "Enciclopedia", Icons.Filled.Search),
    Collection("collection", "Colección", Icons.Filled.Favorite),
    Identify("identify", "Identificar", Icons.Filled.Info)
}

fun NavHostController.goTo(route: String) = navigate(route) {
    popUpTo(graph.findStartDestination().id) { saveState = true }
    launchSingleTop = true
    restoreState = true
}

@Composable
fun AvianApp() {
    val nav = rememberNavController()
    val current by nav.currentBackStackEntryAsState()
    val route = current?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                Dest.entries.forEach { d ->
                    NavigationBarItem(
                        selected = route == d.route || (d == Dest.Encyclopedia && route?.startsWith("species") == true),
                        onClick = { nav.goTo(d.route) },
                        icon = { Icon(d.icon, contentDescription = d.label) },
                        label = { Text(d.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(nav, startDestination = Dest.Home.route, modifier = Modifier.padding(padding)) {
            composable(Dest.Home.route) {
                HomeScreen(
                    onNavigate = { if (it == "quiz" || it == "about") nav.navigate(it) else nav.goTo(it) },
                    onOpenSpecies = { nav.navigate("species/$it") }
                )
            }
            composable("quiz") { QuizScreen(onBack = { nav.popBackStack() }) }
            composable("about") { AboutScreen(onBack = { nav.popBackStack() }) }
            composable(Dest.Encyclopedia.route) {
                EncyclopediaScreen(onOpen = { nav.navigate("species/$it") })
            }
            composable(
                "species/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { SpeciesScreen(it.arguments!!.getInt("id"), onBack = { nav.popBackStack() }) }
            composable(Dest.Collection.route) {
                CollectionScreen(onOpen = { nav.navigate("species/$it") })
            }
            composable(Dest.Identify.route) { IdentifyScreen() }
        }
    }
}
