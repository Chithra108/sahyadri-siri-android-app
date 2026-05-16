package com.sahyadrisiri.app.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val label: String = "", val icon: ImageVector? = null, val index: Int = -1) {
    data object Welcome : Screen("welcome")
    data object Map     : Screen("map", "Health Map", Icons.Default.Map, 0)
    data object Alerts  : Screen("alerts", "Alerts", Icons.Default.Notifications, 1)
    data object Wiki    : Screen("wiki", "Wiki", Icons.AutoMirrored.Filled.MenuBook, 2)
}

val BOTTOM_BAR_SCREENS = listOf(Screen.Map, Screen.Alerts, Screen.Wiki)
