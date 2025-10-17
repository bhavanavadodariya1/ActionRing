package com.bhavana.actionring.ui.component

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bhavana.actionring.model.ButtonData
import kotlin.math.cos
import kotlin.math.sin

@Preview
@Composable
fun RingButtonsComponent(
    buttons: List<ButtonData>,
    onButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val radius = 100.dp
    val textRadius = 150.dp // Text positioned further out from buttons

    Box(modifier = modifier) {
        // close Button
        FloatingActionButton(
            onClick = { onButtonClick("close Action ring") },
            modifier = Modifier
                .size(36.dp)
                .align(Alignment.Center),
            shape = CircleShape,
            containerColor = Color.LightGray
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "close",
                modifier = Modifier.size(24.dp),
                tint = Color.Black
            )
        }

        buttons.forEachIndexed { index, buttonData ->
            val angle = (index * 45.0) * Math.PI / 180.0 // Convert to radians
            val angleText = (index * 45.0) * Math.PI / 180.0 // Convert to radians

            // Button position
            val buttonX = (radius.value * cos(angle)).dp
            val buttonY = (radius.value * sin(angle)).dp

            // Text position (further out)
            val textX = (textRadius.value * cos(angleText)).dp
            val textY = (textRadius.value * sin(angleText)).dp

            // Ring Button
            FloatingActionButton(
                onClick = { onButtonClick(buttonData.name) },
                modifier = Modifier
                    .offset(x = buttonX, y = buttonY)
                    .size(36.dp),
                shape = CircleShape,
                containerColor = Color.Black,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = buttonData.icon,
                    contentDescription = buttonData.name,
                    modifier = Modifier.size(24.dp),
                    tint = Color.White
                )
            }

            // Circular Text Label
            Text(
                text = buttonData.name,
                modifier = Modifier
                    .offset(x = textX, y = textY)
                    .wrapContentSize(Alignment.Center)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(2.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )

            Log.i("Bhavana", "index " +index)
            Log.i("Bhavana", "button name " +buttonData.name)
            Log.i("Bhavana", "button x " +buttonX)
            Log.i("Bhavana", "button y " +buttonY)
            Log.i("Bhavana", "text x " +textX)
            Log.i("Bhavana", "text y " +textY)
        }
    }
}