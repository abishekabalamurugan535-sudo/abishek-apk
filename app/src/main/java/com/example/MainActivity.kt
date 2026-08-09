package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.FlowStateViewModel
import com.example.ui.NavTab
import com.example.ui.components.BottomNavBar
import com.example.ui.components.TopBar
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.FocusScreen
import com.example.ui.screens.HabitsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SmartTaskScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                FlowStateApp()
            }
        }
    }
}

@Composable
fun FlowStateApp(
    viewModel: FlowStateViewModel = viewModel()
) {
    val activeTab by viewModel.activeTab.collectAsState()

    Scaffold(
        topBar = {
            TopBar(
                onAvatarClick = { viewModel.selectTab(NavTab.PROFILE) },
                onSettingsClick = { viewModel.selectTab(NavTab.PROFILE) }
            )
        },
        bottomBar = {
            BottomNavBar(
                activeTab = activeTab,
                onTabSelected = { tab -> viewModel.selectTab(tab) }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            when (activeTab) {
                NavTab.FOCUS -> FocusScreen(viewModel = viewModel)
                NavTab.HABITS -> HabitsScreen(viewModel = viewModel)
                NavTab.ADD -> SmartTaskScreen(viewModel = viewModel)
                NavTab.INSIGHTS -> AnalyticsScreen(viewModel = viewModel)
                NavTab.PROFILE -> ProfileScreen(viewModel = viewModel)
            }
        }
    }
}

