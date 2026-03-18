package com.example.simplemovies.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput

@Composable
fun AppProgressIndicator() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            // This gives you the dim effect: Black with 50% opacity
            .background(Color.Black.copy(alpha = 0.5f))
            // This prevents the user from clicking buttons behind the overlay
            .pointerInput(Unit) {},
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}