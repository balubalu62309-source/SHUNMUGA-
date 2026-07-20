package com.shunmugawalls.app.ui.pages

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.with
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.Screen
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.BgColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder
import com.shunmugawalls.app.ui.theme.GradientStart
import com.shunmugawalls.app.ui.theme.GradientEnd
import kotlinx.coroutines.delay

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    val testimonials = listOf(
        Testimonial(1, "Priya Sharma", "Banjara Hills", "The 3D wallpapers completely transformed our living room. The installation team was professional and finished the work precisely on time."),
        Testimonial(2, "Rahul Verma", "Jubilee Hills", "Excellent quality zebra blinds. They fit perfectly and the mechanism is very smooth. Will definitely recommend Shunmuga Walls."),
        Testimonial(3, "Anita Desai", "Gachibowli", "Got custom curtains stitched and installed. The fabric quality is top-notch and the fall is beautiful. Very happy with the service.")
    )

    val designTips = listOf(
        DesignTip(1, "Lighting", "Layer Your Lighting", "Combine ambient, task, and accent lighting. Use sheer curtains to maximize natural daylight while maintaining privacy."),
        DesignTip(2, "Color Matching", "The 60-30-10 Rule", "Dedicate 60% of the room to a dominant color, 30% to a secondary color, and 10% to an accent color for a balanced aesthetic."),
        DesignTip(3, "Material Care", "Maintaining Wallpapers", "For vinyl wallpapers, a simple wipe down with a damp cloth keeps them fresh. Avoid abrasive cleaners to protect the texture."),
        DesignTip(4, "Space Illusion", "Vertical Lines Add Height", "Using floor-to-ceiling curtains or vertically striped wallpapers can trick the eye into thinking ceilings are higher than they actually are.")
    )

    var currentTipIdx by remember { mutableStateOf(0) }

    // Automatic design insights carousel cycle (6 seconds interval)
    LaunchedEffect(Unit) {
        while (true) {
            delay(6000)
            currentTipIdx = (currentTipIdx + 1) % designTips.size
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(scrollState)
            .padding(vertical = 24.dp)
    ) {
        // --- SECTION 1: HERO ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = "TRANSFORM YOUR",
                style = MaterialTheme.typography.displayLarge,
                color = InkColor,
                lineHeight = 36.sp,
                fontSize = 32.sp
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "SPACE WITH ",
                    style = MaterialTheme.typography.displayLarge,
                    color = InkColor,
                    lineHeight = 36.sp,
                    fontSize = 32.sp
                )
                Text(
                    text = "LUXURY",
                    style = MaterialTheme.typography.displayLarge.copy(
                        brush = Brush.linearGradient(listOf(GradientStart, GradientEnd))
                    ),
                    fontWeight = FontWeight.Bold,
                    lineHeight = 36.sp,
                    fontSize = 32.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Exclusive collection of premium wall coverings and bespoke window treatments.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = { onNavigate(Screen.Booking.route) },
                modifier = Modifier.wrapContentSize(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = InkColor),
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, InkColor)
            ) {
                Text(
                    text = "BOOK APPOINTMENT",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SECTION 2: STATS ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .background(GrayBg)
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem("10+", "YEARS EXP")
            StatItem("2500+", "HOMES")
            StatItem("48h", "INSTALL")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SECTION 3: SERVICES OVERVIEW ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "OUR SERVICES [01]",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            val overviewServices = listOf(
                OverviewService("WALLPAPERS", "PVC, 3D, Luxury, Custom"),
                OverviewService("BLINDS", "Roller, Zebra, Roman, Wooden"),
                OverviewService("CURTAINS", "Blackout, Sheer, Motorized"),
                OverviewService("MESH DOORS", "Magnetic, Security, Sliding")
            )

            overviewServices.forEach { s ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .border(BorderStroke(1.dp, GrayBorder))
                        .padding(20.dp)
                ) {
                    Column {
                        Text(
                            text = s.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkColor
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = s.desc,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SECTION 4: TESTIMONIALS ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "REVIEWS [02]",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
                Text(
                    text = "VIEW ALL",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkColor,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigate(Screen.Reviews.route) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            testimonials.forEach { t ->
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
                            repeat(5) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = AccentColor,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(
                            text = "\"${t.text}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkColor,
                            lineHeight = 18.sp,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        Text(
                            text = t.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontSize = 16.sp,
                            color = InkColor
                        )
                        Text(
                            text = t.location.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SECTION 5: DESIGN INSIGHTS CAROUSEL ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "DESIGN INSIGHTS [03]",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, GrayBorder)),
                colors = CardDefaults.cardColors(containerColor = GrayBg)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = AccentColor,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = "INTERIOR DESIGN TIPS",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                    ) {
                        val tip = designTips[currentTipIdx]
                        Column {
                            Text(
                                text = tip.category.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = AccentColor,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                            Text(
                                text = tip.title,
                                style = MaterialTheme.typography.headlineMedium,
                                fontSize = 18.sp,
                                color = InkColor,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            Text(
                                text = tip.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray,
                                lineHeight = 18.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        designTips.forEachIndexed { idx, _ ->
                            Box(
                                modifier = Modifier
                                    .height(4.dp)
                                    .width(if (idx == currentTipIdx) 32.dp else 16.dp)
                                    .background(
                                        if (idx == currentTipIdx) AccentColor else GrayBorder
                                    )
                                    .clickable { currentTipIdx = idx }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.StatItem(number: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.weight(1f)
    ) {
        Text(
            text = number,
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = AccentColor
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            fontSize = 8.sp,
            textAlign = TextAlign.Center
        )
    }
}

data class Testimonial(val id: Int, val name: String, val location: String, val text: String)
data class DesignTip(val id: Int, val category: String, val title: String, val text: String)
data class OverviewService(val title: String, val desc: String)
