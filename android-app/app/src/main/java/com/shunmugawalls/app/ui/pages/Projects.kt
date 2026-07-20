package com.shunmugawalls.app.ui.pages

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.Screen
import com.shunmugawalls.app.ui.components.BeforeAfterSlider
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.BgColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder

@Composable
fun ProjectsScreen(
    onNavigate: (String) -> Unit
) {
    val categories = listOf("All", "Wallpapers", "Blinds", "Curtains", "Mesh Doors")
    val installationTypes = listOf("All", "Residential", "Commercial", "Luxury")

    var selectedCategory by remember { mutableStateOf("All") }
    var selectedInstallType by remember { mutableStateOf("All") }

    val projects = listOf(
        ProjectItem(1, "Modern Minimalist Living", "Wallpapers", "Residential", "Premium textured wallpaper installation adding depth to a minimalist living room."),
        ProjectItem(2, "Corporate Boardroom", "Blinds", "Commercial", "Motorized zebra blinds providing flexible light control for a corporate space."),
        ProjectItem(3, "Luxury Bedroom Suite", "Curtains", "Luxury", "Custom floor-to-ceiling blackout curtains layered with premium sheer."),
        ProjectItem(4, "Art Deco Hallway", "Wallpapers", "Luxury", "Geometric art deco wallpaper making a bold statement in a transitional space."),
        ProjectItem(5, "Smart Home Integration", "Blinds", "Luxury", "Automated roller blinds integrated with smart home systems."),
        ProjectItem(6, "Botanical Accent Wall", "Wallpapers", "Residential", "Vibrant floral wallpaper creating a stunning focal point in a dining area."),
        ProjectItem(7, "Breezy Balcony Transition", "Mesh Doors", "Residential", "High-quality sliding mesh doors offering seamless indoor-outdoor flow."),
        ProjectItem(8, "Executive Office", "Blinds", "Commercial", "Sleek wooden blinds offering privacy and elegance for executive spaces.")
    )

    val filteredProjects = projects.filter { p ->
        (selectedCategory == "All" || p.category == selectedCategory) &&
        (selectedInstallType == "All" || p.installationType == selectedInstallType)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = "OUR PROJECTS",
            style = MaterialTheme.typography.displayLarge,
            color = InkColor,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Explore our portfolio of recent transformations. From elegant window treatments to striking wall coverings, see how we bring spaces to life.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            lineHeight = 22.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // --- SECTION: SLIDERS ---
        Text(
            text = "TRANSFORMATIONS",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = InkColor,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        BeforeAfterSlider(
            beforeLabel = "Bare Wall",
            afterLabel = "Premium Wallpaper",
            beforeColor = Color(0xFFDCDCDC),
            afterColor = Color(0xFFEAA15F),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "Living Room Feature Wall",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        BeforeAfterSlider(
            beforeLabel = "Standard Window",
            afterLabel = "Motorized Blinds",
            beforeColor = Color(0xFFE0E0E0),
            afterColor = Color(0xFF708090),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "Smart Home Window Treatments",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        )

        Divider(color = GrayBorder, modifier = Modifier.padding(bottom = 24.dp))

        // --- FILTER CHIPS ---
        Text(
            text = "PRODUCT TYPE",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Displaying first row of product filters
            categories.take(3).forEach { cat ->
                FilterChipItem(cat, selectedCategory == cat) { selectedCategory = cat }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Displaying remaining product filters
            categories.drop(3).forEach { cat ->
                FilterChipItem(cat, selectedCategory == cat) { selectedCategory = cat }
            }
        }

        Text(
            text = "INSTALLATION TYPE",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            installationTypes.take(4).forEach { type ->
                FilterChipItem(type, selectedInstallType == type) { selectedInstallType = type }
            }
        }

        // --- PROJECTS GRID LIST ---
        filteredProjects.forEach { project ->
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
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = project.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentColor,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = project.installationType,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 20.sp,
                    color = InkColor,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    lineHeight = 18.sp
                )
            }
        }

        if (filteredProjects.isEmpty()) {
            Text(
                text = "No projects match the selected filters.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- CALL TO ACTION ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .background(GrayBg)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ready to start your project?",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 20.sp,
                color = InkColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Book a free consultation and let our experts help you choose the perfect materials for your space.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Button(
                onClick = { onNavigate(Screen.Booking.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = InkColor,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "BOOK APPOINTMENT",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun FilterChipItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clickable { onClick() },
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, if (isSelected) InkColor else GrayBorder),
        color = if (isSelected) InkColor else Color.Transparent
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else InkColor,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

data class ProjectItem(
    val id: Int,
    val title: String,
    val category: String,
    val installationType: String,
    val description: String
)
