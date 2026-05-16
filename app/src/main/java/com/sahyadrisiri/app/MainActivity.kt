package com.sahyadrisiri.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sahyadrisiri.app.ui.BOTTOM_BAR_SCREENS
import com.sahyadrisiri.app.ui.Screen
import com.sahyadrisiri.app.ui.WelcomeScreen
import com.sahyadrisiri.app.ui.alerts.AlertsScreen
import com.sahyadrisiri.app.ui.map.MapScreen
import com.sahyadrisiri.app.ui.report.ReportBottomSheet
import com.sahyadrisiri.app.ui.theme.SahyadriSiriTheme
import com.sahyadrisiri.app.ui.theme.SiriBlue100
import com.sahyadrisiri.app.ui.theme.SiriBlue600
import com.sahyadrisiri.app.ui.theme.SiriBlue900
import com.sahyadrisiri.app.ui.wiki.WikiScreen
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SahyadriSiriTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Welcome.route
                ) {
                    composable(Screen.Welcome.route) {
                        WelcomeScreen(onGetStarted = {
                            navController.navigate("main_app") {
                                popUpTo(Screen.Welcome.route) { inclusive = true }
                            }
                        })
                    }
                    composable("main_app") {
                        SahyadriSiriApp()
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SahyadriSiriApp() {
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = { BOTTOM_BAR_SCREENS.size })
    var showReportSheet by remember { mutableStateOf(false) }

    // Navigation fix: Back button returns to Map tab if on Alerts/Wiki
    if (pagerState.currentPage != 0) {
        BackHandler {
            scope.launch {
                pagerState.animateScrollToPage(0)
            }
        }
    }

    Scaffold(
        topBar = {
            Surface(
                color = Color.White,
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(SiriBlue600),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.WaterDrop, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Sahyadri-Siri",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = SiriBlue900
                        )
                        Text(
                            "Community Water Health Map",
                            fontSize = 11.sp,
                            color = SiriBlue600.copy(alpha = 0.7f),
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFEF4444).copy(alpha = 0.12f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(
                                Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFEF4444))
                            )
                            Text("LIVE", fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFEF4444), letterSpacing = 1.sp)
                        }
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                BOTTOM_BAR_SCREENS.forEach { screen ->
                    val selected = pagerState.currentPage == screen.index
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(screen.index)
                            }
                        },
                        icon = {
                            screen.icon?.let {
                                Icon(
                                    it,
                                    contentDescription = screen.label,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        label = { Text(screen.label, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SiriBlue600,
                            selectedTextColor = SiriBlue600,
                            indicatorColor = SiriBlue100
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            userScrollEnabled = pagerState.currentPage != 0,
            beyondViewportPageCount = 1
        ) { pageIndex ->
            when (pageIndex) {
                0 -> MapScreen(onReportClick = { showReportSheet = true })
                1 -> AlertsScreen()
                2 -> WikiScreen()
            }
        }
    }

    if (showReportSheet) {
        ReportBottomSheet(onDismiss = { showReportSheet = false })
    }
}
