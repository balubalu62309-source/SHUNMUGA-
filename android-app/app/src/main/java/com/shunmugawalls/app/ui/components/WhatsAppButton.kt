package com.shunmugawalls.app.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.shunmugawalls.app.ui.theme.WhatsappGreen

@Composable
fun WhatsAppButton() {
    val context = LocalContext.current
    val phoneNumber = "912211471327"
    val whatsappUrl = "https://wa.me/$phoneNumber"

    Box(
        modifier = Modifier
            .padding(16.dp)
            .size(56.dp)
            .background(WhatsappGreen, CircleShape)
            .clickable {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(whatsappUrl))
                context.startActivity(intent)
            },
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.size(28.dp)) {
            val r = size.minDimension / 2
            drawCircle(
                color = Color.White,
                radius = r
            )
            drawCircle(
                color = WhatsappGreen,
                radius = r * 0.82f
            )
        }
        Icon(
            imageVector = Icons.Default.Call,
            contentDescription = "WhatsApp",
            tint = Color.White,
            modifier = Modifier.size(20.dp)
        )
    }
}
