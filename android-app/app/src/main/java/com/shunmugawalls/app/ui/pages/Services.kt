package com.shunmugawalls.app.ui.pages

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.Screen
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder

@Composable
fun ServicesScreen(
    onNavigate: (String) -> Unit
) {
    val services = listOf(
        ServiceGroup(
            "Wallpapers",
            "Elevate your walls with our premium collection of wallpapers, ranging from luxury textures to custom prints.",
            listOf("PVC Wallpaper", "3D Wallpaper", "Floral Wallpaper", "Kids Wallpaper", "Office Wallpaper", "Luxury Wallpaper", "Golden Coil Wallpaper", "Custom Wallpaper")
        ),
        ServiceGroup(
            "Blinds",
            "Control light and privacy with our stylish, custom-fitted window blinds available in multiple materials.",
            listOf("Roller Blinds", "Zebra Blinds", "Roman Blinds", "Wooden Blinds", "Vertical Blinds", "Venetian Blinds", "Golden Coil Blinds", "Custom Blinds")
        ),
        ServiceGroup(
            "Curtains",
            "Add elegance to your living spaces with our premium selection of tailored curtains.",
            listOf("Premium Curtains", "Blackout Curtains", "Sheer Curtains", "Motorized Curtains", "Custom Curtains")
        ),
        ServiceGroup(
            "Mesh Doors",
            "Keep insects out while letting fresh air in with our durable and functional mesh door solutions.",
            listOf("Magnetic Mesh Doors", "Sliding Mesh Doors", "Mosquito Mesh", "Security Mesh Doors")
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = "OUR SERVICES",
            style = MaterialTheme.typography.displayLarge,
            color = InkColor,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Discover our comprehensive range of interior solutions designed to transform your space with elegance and style.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            lineHeight = 22.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        services.forEachIndexed { idx, s ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .border(BorderStroke(1.dp, GrayBorder))
                    .padding(24.dp)
            ) {
                Text(
                    text = "0${idx + 1}",
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentColor,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = s.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkColor,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                Text(
                    text = s.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    lineHeight = 18.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Subitems grid
                Column(
                    modifier = Modifier.padding(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    s.items.chunked(2).forEach { pair ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            pair.forEach { item ->
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .background(AccentColor)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = item,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkColor
                                    )
                                }
                            }
                            if (pair.size < 2) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                OutlinedButton(
                    onClick = { onNavigate(Screen.Booking.route) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = InkColor),
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, InkColor)
                ) {
                    Text(
                        text = "BOOK ${s.title.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- BLOG / DESIGN JOURNAL SECTION ---
        Text(
            text = "DESIGN JOURNAL",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Inspiration & Tips",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 28.sp,
            color = InkColor,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        val blogPosts = listOf(
            BlogPost("Choosing the Perfect Wallpaper for Small Spaces", "Design Tips", "Learn how to use vertical stripes and light-colored patterns to make any compact room feel more spacious and inviting."),
            BlogPost("The Psychology of Color in Interior Design", "Inspiration", "Discover how different hues affect mood and energy levels, and how to select the right color palette for your home."),
            BlogPost("Curtains vs. Blinds: What's Right for You?", "Materials", "A comprehensive guide to weighing the pros and cons of curtains and blinds based on your privacy needs and aesthetic.")
        )

        blogPosts.forEach { post ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .border(BorderStroke(1.dp, GrayBorder))
                    .background(GrayBg)
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = post.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = post.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 18.sp,
                    color = InkColor,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = post.excerpt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

data class ServiceGroup(val title: String, val description: String, val items: List<String>)
data class BlogPost(val title: String, val category: String, val excerpt: String)
