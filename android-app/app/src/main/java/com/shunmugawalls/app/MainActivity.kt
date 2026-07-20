package com.shunmugawalls.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.shunmugawalls.app.ui.components.AppNavbar
import com.shunmugawalls.app.ui.components.NavDrawerContent
import com.shunmugawalls.app.ui.components.AppFooter
import com.shunmugawalls.app.ui.components.WhatsAppButton
import com.shunmugawalls.app.ui.pages.*
import com.shunmugawalls.app.ui.theme.ShunmugaWallsTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShunmugaWallsTheme {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavDrawerContent(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onClose = {
                        coroutineScope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                AppNavbar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    drawerState = drawerState,
                    onMenuClick = {
                        coroutineScope.launch { drawerState.open() }
                    }
                )
            },
            bottomBar = {
                // We embed the footer directly within scrollable views to match web design,
                // so we don't put a fixed bottomBar here except the WhatsAppButton overlays.
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                // Navigation graph
                NavHost(
                    navController = navController,
                    startDestination = Screen.Home.route,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(Screen.Home.route) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            HomeContainer(
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }
                    }
                    composable(Screen.Services.route) {
                        ServicesContainer(
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    composable(Screen.Projects.route) {
                        ProjectsContainer(
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    composable(Screen.Reviews.route) {
                        ReviewsContainer()
                    }
                    composable(Screen.Calculator.route) {
                        CalculatorContainer()
                    }
                    composable(Screen.Booking.route) {
                        BookingContainer()
                    }
                }

                // Overlay WhatsApp Floating Button
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                ) {
                    WhatsAppButton()
                }
            }
        }
    }
}

@Composable
fun HomeContainer(onNavigate: (String) -> Unit) {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            HomeScreen(onNavigate = onNavigate)
        }
        item {
            AppFooter()
        }
    }
}

@Composable
fun ServicesContainer(onNavigate: (String) -> Unit) {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            ServicesScreen(onNavigate = onNavigate)
        }
        item {
            AppFooter()
        }
    }
}

@Composable
fun ProjectsContainer(onNavigate: (String) -> Unit) {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            ProjectsScreen(onNavigate = onNavigate)
        }
        item {
            AppFooter()
        }
    }
}

@Composable
fun ReviewsContainer() {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            ReviewsScreen()
        }
        item {
            AppFooter()
        }
    }
}

@Composable
fun CalculatorContainer() {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            CalculatorScreen()
        }
        item {
            AppFooter()
        }
    }
}

@Composable
fun BookingContainer() {
    androidx.compose.foundation.lazy.LazyColumn {
        item {
            BookingScreen()
        }
        item {
            AppFooter()
        }
    }
}
