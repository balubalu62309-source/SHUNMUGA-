package com.shunmugawalls.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.Screen
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.BgColor

@Composable
fun AppNavbar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    drawerState: DrawerState,
    onMenuClick: () -> Unit
) {
    val navLinks = listOf(
        Screen.Home,
        Screen.Services,
        Screen.Projects,
        Screen.Reviews,
        Screen.Calculator,
        Screen.Booking
    )

    Surface(
        color = BgColor,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(AccentColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "S",
                        fontWeight = FontWeight.Bold,
                        color = InkColor,
                        fontFamily = FontFamily.Serif,
                        fontSize = 20.sp
                    )
                }
                Column {
                    Text(
                        text = "SHUNMUGA WALLS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = InkColor
                    )
                    Text(
                        text = "Premium Wallpapers & Blinds",
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 8.sp,
                        color = Color.Gray
                    )
                }
            }

            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = InkColor
                )
            }
        }
    }
}

@Composable
fun NavDrawerContent(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onClose: () -> Unit
) {
    val navLinks = listOf(
        Screen.Home,
        Screen.Services,
        Screen.Projects,
        Screen.Reviews,
        Screen.Calculator,
        Screen.Booking
    )

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(BgColor)
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SHUNMUGA WALLS",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close Menu",
                    tint = InkColor
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        navLinks.forEach { screen ->
            val isSelected = currentRoute == screen.route
            TextButton(
                onClick = {
                    onNavigate(screen.route)
                    onClose()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = ButtonDefaults.textButtonColors(
                    containerColor = if (isSelected) AccentColor.copy(alpha = 0.15f) else Color.Transparent,
                    contentColor = if (isSelected) InkColor else InkColor.copy(alpha = 0.7f)
                )
            ) {
                Text(
                    text = screen.title.uppercase(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "HYDERABAD, IN",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 16.dp)
        )
    }
}
