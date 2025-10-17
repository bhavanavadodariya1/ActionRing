package com.bhavana.actionring.ui.screen

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bhavana.actionring.ui.component.RingButtonsComponent
import com.bhavana.actionring.ui.component.ToggleButton
import com.bhavana.actionring.viewmodel.MainViewModel

@Composable
fun RingButtonsScreen(
    viewModel: MainViewModel = viewModel()
) {
    val context = LocalContext.current
    val isRingVisible by viewModel.isRingVisible
    val selectedButton by viewModel.selectedButton

    // Handle button clicks with toast
    LaunchedEffect(selectedButton) {
        selectedButton?.let { buttonName ->
            Toast.makeText(context, "$buttonName clicked!", Toast.LENGTH_SHORT).show()
            viewModel.clearSelectedButton()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Toggle Button at top
            ToggleButton(
                isRingVisible = isRingVisible,
                onToggle = { viewModel.toggleRingVisibility() },
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 64.dp)
            )

            // Ring of buttons with animation
            AnimatedVisibility(
                visible = isRingVisible,
                enter = scaleIn(
                    animationSpec = tween(500),
                    initialScale = 0f
                ) + fadeIn(animationSpec = tween(500)),
                exit = scaleOut(
                    animationSpec = tween(300),
                    targetScale = 0f
                ) + fadeOut(animationSpec = tween(300)),
                modifier = Modifier.align(Alignment.Center)
            ) {
                RingButtonsComponent(
                    buttons = viewModel.ringButtons,
                    onButtonClick = { buttonName ->
                        viewModel.onButtonClick(buttonName)
                    }
                )
            }
        }
    }
}