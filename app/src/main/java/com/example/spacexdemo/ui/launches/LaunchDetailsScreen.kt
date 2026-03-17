package com.example.spacexdemo.ui.launches

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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

@Composable
fun LaunchDetailsScreen(launchDetailsViewModel: LaunchDetailsViewModel) {
    val launchDetailsState by launchDetailsViewModel.launchDetailsState.collectAsState()

    Box(Modifier.fillMaxSize()) {
        launchDetailsState.launch?.let {
            Card(Modifier.padding(8.dp)) {
                Column() {
                    Text(it.name, style = MaterialTheme.typography.titleLarge)
                    HorizontalDivider()
                    Text(
                        it.details ?: "N/A",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        if (launchDetailsState.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }

        launchDetailsState.error?.let {
            Text(text = it, Modifier.align(Alignment.Center))
        }
    }
}