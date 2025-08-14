package com.example.try_30

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.try_30.ui.ActivityViewModel
import com.example.try_30.ui.components.ActivityDetailScreen
import com.example.try_30.ui.components.TreasureMapScreen
import com.example.try_30.ui.theme.Try30Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Try30Theme {
                Try30App()
            }
        }
    }
}

@Composable
fun Try30App(viewModel: ActivityViewModel = viewModel()) {
    val navController = rememberNavController()
    val activities by viewModel.activities.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopAppBar() },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "map",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("map") {
                TreasureMapScreen(
                    activities = activities,
                    onStartClick = { activity ->
                        viewModel.startActivity(activity)
                        navController.navigate("current")
                    },
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            composable("current") {
                val currentActivity by viewModel.currentActivity.collectAsStateWithLifecycle()
                currentActivity?.let { act ->
                    ActivityDetailScreen(
                        activity = act,
                        onComplete = {
                            viewModel.completeCurrentActivity()
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}