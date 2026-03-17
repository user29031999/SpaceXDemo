package com.example.spacexdemo.ui.launches

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spacexdemo.model.Launch

@Composable
fun LaunchesScreen(launchesViewModel: LaunchesViewModel, onLaunchClick: (Launch) -> Unit) {
    val launchesState by launchesViewModel.launchesState.collectAsState()

    Box(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize()) {
            val launches = launchesState.launches
            items(launches) { launch ->
                Card(
                    Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .clickable(
                            onClick = { onLaunchClick(launch) }
                        )
                ) {
                    Column(Modifier.padding(6.dp)) {
                        Text(launch.name, style = MaterialTheme.typography.titleMedium)
                        HorizontalDivider()
                        Text(launch.details ?: "N/A", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        if (launchesState.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }

        launchesState.error?.let {
            Text(it)
        }
    }
}