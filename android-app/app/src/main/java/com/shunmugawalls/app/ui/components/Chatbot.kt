package com.shunmugawalls.app.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.ChatBotTitleBar
import com.shunmugawalls.app.ui.theme.ChatBotBg

@Composable
fun ChatbotDialog(
    onClose: () -> Unit
) {
    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessageItem("model", "Hi! I'm your AI assistant for Shunmuga Walls. How can I help you transform your home today?")
            )
        )
    }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onClose) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp),
            shape = RoundedCornerShape(12.dp),
            color = Color.White
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Title bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ChatBotTitleBar)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Shunmuga Walls AI",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    IconButton(onClick = onClose) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                    }
                }

                // Messages area
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .background(ChatBotBg)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { msg ->
                        val isUser = msg.role == "user"
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = if (isUser) AccentColor else Color.White,
                                        shape = RoundedCornerShape(
                                            topStart = 12.dp,
                                            topEnd = 12.dp,
                                            bottomStart = if (isUser) 12.dp else 0.dp,
                                            bottomEnd = if (isUser) 0.dp else 12.dp
                                        )
                                    )
                                    .border(
                                        width = if (isUser) 0.dp else 1.dp,
                                        color = if (isUser) Color.Transparent else Color.LightGray,
                                        shape = RoundedCornerShape(
                                            topStart = 12.dp,
                                            topEnd = 12.dp,
                                            bottomStart = if (isUser) 12.dp else 0.dp,
                                            bottomEnd = if (isUser) 0.dp else 12.dp
                                        )
                                    )
                                    .padding(12.dp)
                                    .widthIn(max = 220.dp)
                            ) {
                                Text(
                                    text = msg.parts,
                                    color = if (isUser) Color.Black else InkColor,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }

                    if (isLoading) {
                        item {
                            Box(
                                modifier = Modifier
                                    .background(Color.White, shape = RoundedCornerShape(8.dp))
                                    .padding(12.dp)
                            ) {
                                Text("Thinking...", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                }

                // Input Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        placeholder = { Text("Ask about wallpapers...", fontSize = 14.sp) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        shape = RoundedCornerShape(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (input.isNotBlank()) {
                                val userMessage = input
                                messages = messages + ChatMessageItem("user", userMessage)
                                input = ""
                                isLoading = true

                                // Basic response heuristic
                                val reply = when {
                                    userMessage.contains("price", ignoreCase = true) || userMessage.contains("cost", ignoreCase = true) -> {
                                        "Our prices vary depending on the product category. For instance, Premium Wallpapers start at ₹120/sq ft. Please use our interactive Price Calculator screen for detailed estimates!"
                                    }
                                    userMessage.contains("wallpaper", ignoreCase = true) -> {
                                        "We offer PVC, 3D, Luxury, Canvas, and premium custom options. Installation typically completes in 48 hours."
                                    }
                                    userMessage.contains("blind", ignoreCase = true) -> {
                                        "Our window blinds collection includes Zebra, Roller, Roman, and premium wooden options with smart motorization."
                                    }
                                    userMessage.contains("curtain", ignoreCase = true) -> {
                                        "We offer premium bespoke curtains (including sheer and blackout options) tailored to your dimensions."
                                    }
                                    else -> {
                                        "Thank you! You can reach our design consultants directly at +91 2211471327 or by scheduling an appointment on our Book Now screen."
                                    }
                                }

                                // Delay heuristic response
                                messages = messages + ChatMessageItem("model", reply)
                                isLoading = false
                            }
                        },
                        enabled = !isLoading && input.isNotBlank()
                    ) {
                        Icon(imageVector = Icons.Default.Send, contentDescription = "Send", tint = AccentColor)
                    }
                }
            }
        }
    }
}

data class ChatMessageItem(val role: String, val parts: String)
