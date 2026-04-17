package com.example.bottomnavbar

import android.content.Intent
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bottomnavbar.Screens.HomeScreen
import com.example.bottomnavbar.Screens.FavoritesScreen
import com.example.bottomnavbar.Screens.NotificationScreen
import com.example.bottomnavbar.Screens.SettingsScreen
import com.example.bottomnavbar.Screens.UbicationScreen

@Composable
fun MainScreen() {
    val context = LocalContext.current

    var selectedIndex by rememberSaveable { mutableStateOf(0) }
    var fabExpanded by rememberSaveable { mutableStateOf(false) }

    val navItemList = listOf(
        NavItem(stringResource(R.string.home_screen), Icons.Default.Home),
        NavItem(stringResource(R.string.favorites_screen), Icons.Default.Favorite),
        NavItem(stringResource(R.string.notification_screen), Icons.Default.Notifications),
        NavItem(stringResource(R.string.settings_screen), Icons.Default.Settings),
        NavItem(stringResource(R.string.ubication_screen), Icons.Default.LocationOn)
    )

    val isUbicationScreen = selectedIndex == 4

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                AnimatedVisibility(visible = fabExpanded) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        SmallFloatingActionButton(
                            onClick = {
                                val sendIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, "¡Revisa mi app!")
                                    type = "text/plain"
                                }
                                val shareIntent = Intent.createChooser(sendIntent, null)
                                context.startActivity(shareIntent)
                            },
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = "Compartir")
                        }

                        SmallFloatingActionButton(
                            onClick = {
                                val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                                context.startActivity(intent)
                            },
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(Icons.Default.Info, contentDescription = "Idioma")
                        }

                        SmallFloatingActionButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                    data = android.net.Uri.parse("mailto:profesor@ejemplo.com")
                                    putExtra(Intent.EXTRA_SUBJECT, "Práctica BottomNav")
                                }
                                context.startActivity(intent)
                            },
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(Icons.Default.Email, contentDescription = "Correo")
                        }
                    }
                }

                FloatingActionButton(onClick = { fabExpanded = !fabExpanded }) {
                    Icon(
                        imageVector = if (fabExpanded) Icons.Default.Close else Icons.Default.Add,
                        contentDescription = "Menú FAB"
                    )
                }
            }
        },
        bottomBar = {
            if (!isUbicationScreen) {
                NavigationBar {
                    navItemList.forEachIndexed { index, navItem ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index },
                            icon = {
                                Icon(
                                    imageVector = navItem.icon,
                                    contentDescription = navItem.label
                                )
                            },
                            label = { Text(text = navItem.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        ContentScreen(
            modifier = Modifier.padding(innerPadding),
            selectedIndex = selectedIndex
        ) {
            selectedIndex = 0
        }
    }
}

@Composable
fun ContentScreen(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    onBackToHome: () -> Unit
) {
    when (selectedIndex) {
        0 -> HomeScreen(modifier)
        1 -> FavoritesScreen(modifier)
        2 -> NotificationScreen(modifier)
        3 -> SettingsScreen(modifier)
        4 -> UbicationScreen(modifier = modifier, onBackToHome = onBackToHome)
    }
}