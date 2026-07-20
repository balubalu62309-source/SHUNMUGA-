package com.shunmugawalls.app.ui.pages

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder

@Composable
fun ReviewsScreen() {
    val context = LocalContext.current
    val tabs = listOf("all", "wallpapers", "blinds", "curtains")
    var selectedTab by remember { mutableStateOf("all") }

    val allReviews = listOf(
        ReviewItem(1, "Priya Sharma", "Banjara Hills", "wallpapers", "The 3D wallpapers completely transformed our living room. The installation team was professional and finished the work precisely on time.", 5),
        ReviewItem(2, "Rahul Verma", "Jubilee Hills", "blinds", "Excellent quality zebra blinds. They fit perfectly and the mechanism is very smooth. Will definitely recommend Shunmuga Walls.", 5),
        ReviewItem(3, "Anita Desai", "Gachibowli", "curtains", "Got custom curtains stitched and installed. The fabric quality is top-notch and the fall is beautiful. Very happy with the service.", 5),
        ReviewItem(4, "Vikram Reddy", "Kondapur", "wallpapers", "Amazing selection of PVC wallpapers. The team helped us choose the right pattern for our office. Professional installation with zero mess.", 5),
        ReviewItem(5, "Sneha Rao", "Madhapur", "blinds", "Installed motorized roller blinds in my home theater. The experience was seamless from measurement to installation. Highly recommended!", 4),
        ReviewItem(6, "Kiran Kumar", "Secunderabad", "wallpapers", "Used their floral wallpaper for a feature wall in our bedroom. It looks stunning. Great price and excellent workmanship.", 5)
    )

    val filteredReviews = if (selectedTab == "all") {
        allReviews
    } else {
        allReviews.filter { it.service == selectedTab }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = "CUSTOMER REVIEWS",
            style = MaterialTheme.typography.displayLarge,
            color = InkColor,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Read what our clients have to say about their experience with Shunmuga Walls. We take pride in delivering exceptional service and premium quality products.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            lineHeight = 22.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // --- TAB BAR ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.take(2).forEach { tab ->
                val isSelected = selectedTab == tab
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = tab },
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, if (isSelected) InkColor else GrayBorder),
                    color = if (isSelected) InkColor else Color.Transparent
                ) {
                    Text(
                        text = tab.uppercase(),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else InkColor,
                        modifier = Modifier.padding(vertical = 10.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.drop(2).forEach { tab ->
                val isSelected = selectedTab == tab
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = tab },
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, if (isSelected) InkColor else GrayBorder),
                    color = if (isSelected) InkColor else Color.Transparent
                ) {
                    Text(
                        text = tab.uppercase(),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else InkColor,
                        modifier = Modifier.padding(vertical = 10.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // --- REVIEWS LIST ---
        filteredReviews.forEach { review ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .border(BorderStroke(1.dp, GrayBorder)),
                colors = CardDefaults.cardColors(containerColor = GrayBg)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        repeat(review.rating) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = AccentColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Text(
                        text = "\"${review.text}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkColor,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Text(
                        text = review.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontSize = 16.sp,
                        color = InkColor
                    )
                    Text(
                        text = review.location.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        fontSize = 10.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SHARE EXPERIENCE ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .background(GrayBg)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Share Your Experience",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 20.sp,
                color = InkColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Have you recently transformed your space with Shunmuga Walls? We would love to hear your thoughts and see the results!",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://g.page/r/your-google-review-link"))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = InkColor,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "WRITE A REVIEW",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

data class ReviewItem(
    val id: Int,
    val name: String,
    val location: String,
    val service: String,
    val text: String,
    val rating: Int
)
