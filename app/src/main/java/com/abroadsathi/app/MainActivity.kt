package com.abroadsathi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckSquare
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.Strings
import com.abroadsathi.app.ui.screens.*
import com.abroadsathi.app.ui.theme.AbroadSathiTheme
import com.abroadsathi.app.ui.theme.EmeraldPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AbroadSathiTheme {
                AbroadSathiApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AbroadSathiApp() {
    var locale by remember { mutableStateOf(AppLocale.NE) }
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "home"

    val navItems = listOf(
        Triple("home", Strings.navHome(locale), Icons.Default.Home),
        Triple("calculator", Strings.navCalculator(locale), Icons.Default.Calculate),
        Triple("consultants", Strings.navConsultants(locale), Icons.Default.Star),
        Triple("checklist", Strings.navChecklist(locale), Icons.Default.CheckSquare),
        Triple("community", Strings.navCommunity(locale), Icons.Default.Forum)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = Strings.appName(locale),
                        fontWeight = FontWeight.Bold,
                        color = EmeraldPrimary
                    )
                },
                actions = {
                    OutlinedButton(
                        onClick = {
                            locale = if (locale == AppLocale.NE) AppLocale.EN else AppLocale.NE
                        }
                    ) {
                        Text(Strings.langToggle(locale))
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                navItems.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = currentRoute == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, maxLines = 1) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController = navController, startDestination = "home") {
                composable("home") {
                    HomeScreen(locale) { dest ->
                        navController.navigate(dest)
                    }
                }
                composable("calculator") { CalculatorScreen(locale) }
                composable("consultants") { ConsultantsScreen(locale) }
                composable("checklist") { ChecklistScreen(locale) }
                composable("community") { CommunityScreen(locale) }
            }
        }
    }
}
