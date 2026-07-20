package com.shunmugawalls.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.ui.theme.InkColor

@Composable
fun BeforeAfterSlider(
    beforeLabel: String = "Before",
    afterLabel: String = "After",
    modifier: Modifier = Modifier,
    beforeColor: Color = Color(0xFFD2D2D2), // Stand-in representation color for bare/empty
    afterColor: Color = Color(0xFFFFB800)  // Stand-in premium accent color for transformed
) {
    var sliderPositionPercent by remember { mutableStateOf(50f) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 10f)
            .background(Color.LightGray)
            .clipToBounds()
            .pointerInput(Unit) {
                detectDragGestures { change, _ ->
                    change.consume()
                    val x = change.position.x
                    sliderPositionPercent = ((x / size.width) * 100).coerceIn(0f, 100f)
                }
            }
    ) {
        // Under layer (After image / color)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(afterColor)
        ) {
            Text(
                text = "PREMIUM TRANSFORMED",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = InkColor,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(start = 64.dp)
            )

            // Label
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .background(InkColor.copy(alpha = 0.8f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(text = afterLabel.uppercase(), color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Clip Layer (Before image / color)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val clipWidth = size.width * (sliderPositionPercent / 100f)
            drawRect(
                color = beforeColor,
                size = Size(clipWidth, size.height)
            )
        }

        // Before side text
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            val isLeftVisible = sliderPositionPercent > 20f
            if (isLeftVisible) {
                Text(
                    text = "BARE SPACE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkColor.copy(alpha = 0.6f),
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 24.dp)
                )

                // Label
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(Color.White.copy(alpha = 0.8f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(text = beforeLabel.uppercase(), color = InkColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Slider line and drag handle
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(2.dp)
                .background(Color.White)
                .offset(x = (sliderPositionPercent / 100f).times(1f).dp) // visual indicator
        )

        // Floating thumb at the split ratio
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val xPos = (sliderPositionPercent / 100f) * maxWidth.value
            Box(
                modifier = Modifier
                    .offset(x = xPos.dp - 18.dp, y = maxHeight / 2 - 18.dp)
                    .size(36.dp)
                    .background(Color.White, shape = androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.UnfoldMore,
                    contentDescription = null,
                    tint = InkColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
