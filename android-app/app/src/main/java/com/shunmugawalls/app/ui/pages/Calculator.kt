package com.shunmugawalls.app.ui.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.R
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.BgColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder
import kotlin.math.ceil

@Composable
fun CalculatorScreen() {
    var activeTab by remember { mutableStateOf("wallpaper") }
    var isMeasureGuideOpen by remember { mutableStateOf(false) }
    var customerName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "PRICE CALCULATOR",
                    style = MaterialTheme.typography.displayLarge,
                    color = InkColor
                )
                Text(
                    text = "Get an instant estimate for your home transformation.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    lineHeight = 18.sp
                )
            }
            IconButton(onClick = { isMeasureGuideOpen = true }) {
                Icon(
                    imageVector = Icons.Default.HelpOutline,
                    contentDescription = "How to Measure",
                    tint = InkColor
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Customer Name Input
        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Customer Name", color = Color.Gray) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AccentColor,
                unfocusedBorderColor = GrayBorder
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- CALC TABS ---
        val tabs = listOf("wallpaper", "blinds", "curtains", "meshDoors")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder)),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            tabs.forEach { tab ->
                val isSelected = activeTab == tab
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(if (isSelected) GrayBg else Color.Transparent)
                        .clickable { activeTab = tab }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (tab == "meshDoors") "MESH" else tab.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) AccentColor else InkColor.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- ACTIVE CALCULATOR WORKSPACE ---
        when (activeTab) {
            "wallpaper" -> WallpaperCalc(customerName, onHelp = { isMeasureGuideOpen = true })
            "blinds" -> BlindsCalc(customerName, onHelp = { isMeasureGuideOpen = true })
            "curtains" -> CurtainsCalc(customerName, onHelp = { isMeasureGuideOpen = true })
            "meshDoors" -> MeshDoorsCalc(customerName, onHelp = { isMeasureGuideOpen = true })
        }

        // --- MEASURE GUIDE MODAL ---
        if (isMeasureGuideOpen) {
            AlertDialog(
                onDismissRequest = { isMeasureGuideOpen = false },
                confirmButton = {
                    Button(
                        onClick = { isMeasureGuideOpen = false },
                        colors = ButtonDefaults.buttonColors(containerColor = InkColor)
                    ) {
                        Text("GOT IT")
                    }
                },
                title = {
                    Text(
                        text = "HOW TO MEASURE",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 400.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = "1. Wallpapers",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyLarge,
                            color = AccentColor,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        Text(
                            text = "Height: Measure from the skirting board (baseboard) up to the ceiling.\nWidth: Measure from edge to edge of the wall.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        Text(
                            text = "2. Blinds",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyLarge,
                            color = AccentColor,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        Text(
                            text = "Inside Mount: Measure width/height of window frame inside.\nOutside Mount: Add 3-4 inches to both width and height for proper overlap.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        Text(
                            text = "3. Curtains",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyLarge,
                            color = AccentColor,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        Text(
                            text = "Width: Measure width of pole/track, not window (automatic doubling for gathers is accounted for).\nHeight: Measure top of track to floor or desired drop.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.DarkGray
                        )
                    }
                }
            )
        }
    }
}

@Composable
fun WallpaperCalc(customerName: String, onHelp: () -> Unit) {
    var height by remember { mutableStateOf("10") }
    var width by remember { mutableStateOf("12") }
    var unit by remember { mutableStateOf("feet") }
    var category by remember { mutableStateOf("Premium") }
    var swatch by remember { mutableStateOf("Matte Finish") }
    var customPrice by remember { mutableStateOf("") }

    val prices = mapOf(
        "Premium" to 120.0,
        "Luxury" to 170.0,
        "Golden Coil" to 220.0,
        "Castmas" to 110.0,
        "Canvas" to 160.0,
        "Korean Wallpaper" to 2799.0,
        "Custom" to 0.0
    )

    val swatches = mapOf(
        "Matte Finish" to 0.0,
        "Textured / 3D" to 20.0,
        "Metallic" to 35.0
    )

    val heightVal = height.toDoubleOrNull() ?: 0.0
    val widthVal = width.toDoubleOrNull() ?: 0.0

    var heightFt = heightVal
    var widthFt = widthVal
    if (unit == "cm") {
        heightFt = heightVal * 0.0328084
        widthFt = widthVal * 0.0328084
    }

    val area = heightFt * widthFt
    var rolls = 0
    var pricePerUnit = 0.0
    var materialTotal = 0.0
    var unitLabel = "sq ft"

    if (category == "Korean Wallpaper") {
        rolls = ceil(area / 50.0).toInt()
        pricePerUnit = (prices["Korean Wallpaper"] ?: 0.0) + (swatches[swatch] ?: 0.0)
        materialTotal = rolls * pricePerUnit
        unitLabel = "roll"
    } else {
        val basePrice = if (category == "Custom") (customPrice.toDoubleOrNull() ?: 0.0) else (prices[category] ?: 0.0)
        pricePerUnit = basePrice + (swatches[swatch] ?: 0.0)
        materialTotal = area * pricePerUnit
    }

    val installation = 400.0
    val grandTotal = materialTotal + installation

    Column(modifier = Modifier.fillMaxWidth()) {
        // Form field variables
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(if (unit == "feet") AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                    .border(BorderStroke(1.dp, if (unit == "feet") AccentColor else GrayBorder))
                    .clickable { unit = "feet" }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("FEET", color = InkColor, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(if (unit == "cm") AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                    .border(BorderStroke(1.dp, if (unit == "cm") AccentColor else GrayBorder))
                    .clickable { unit = "cm" }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("CM", color = InkColor, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Height ($unit)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = width,
                onValueChange = { width = it },
                label = { Text("Width ($unit)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("CATEGORY", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        var categoryExpanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .clickable { categoryExpanded = true }
                .padding(16.dp)
        ) {
            Text(category.uppercase(), color = InkColor)
            DropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                prices.keys.forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(cat) },
                        onClick = {
                            category = cat
                            categoryExpanded = false
                        }
                    )
                }
            }
        }

        AnimatedVisibility(visible = category == "Custom") {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedTextField(
                    value = customPrice,
                    onValueChange = { customPrice = it },
                    label = { Text("Custom Price (per sq ft)", color = Color.Gray) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("MATERIAL SWATCH", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            swatches.keys.forEach { swatchItem ->
                val isSelected = swatch == swatchItem
                val charge = swatches[swatchItem] ?: 0.0
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(if (isSelected) AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                        .border(BorderStroke(1.dp, if (isSelected) AccentColor else GrayBorder))
                        .clickable { swatch = swatchItem }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(swatchItem, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = InkColor, textAlign = TextAlign.Center)
                        Text(if (charge == 0.0) "Base" else "+₹$charge/sf", fontSize = 10.sp, color = Color.Gray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        SummaryWorkspace(
            customerName = customerName,
            labels = listOf(
                "Wall Area" to "${String.format("%.2f", area)} sq ft" + (if (rolls > 0) " ($rolls rolls)" else ""),
                "Price per unit" to "₹${String.format("%.2f", pricePerUnit)} / $unitLabel",
                "Material Total" to "₹${String.format("%.2f", materialTotal)}",
                "Installation" to "₹${String.format("%.2f", installation)}"
            ),
            grandTotal = grandTotal
        )
    }
}

@Composable
fun BlindsCalc(customerName: String, onHelp: () -> Unit) {
    var width by remember { mutableStateOf("4") }
    var height by remember { mutableStateOf("5") }
    var qty by remember { mutableStateOf("1") }
    var type by remember { mutableStateOf("Roller Blinds") }
    var swatch by remember { mutableStateOf("Standard Fabric") }
    var motorized by remember { mutableStateOf(false) }
    var customPrice by remember { mutableStateOf("") }

    val prices = mapOf(
        "Roller Blinds" to 179.0,
        "Roman Blinds" to 395.0,
        "Wooden Blinds" to 350.0,
        "Zebra Blinds" to 340.0,
        "Custom" to 0.0
    )

    val swatches = mapOf(
        "Standard Fabric" to 0.0,
        "Blackout Fabric" to 40.0,
        "Sunscreen / Sheer" to 20.0,
        "Wood Finish" to 60.0
    )

    val w = width.toDoubleOrNull() ?: 0.0
    val h = height.toDoubleOrNull() ?: 0.0
    val q = qty.toIntOrNull() ?: 1

    val area = w * h
    val basePrice = if (type == "Custom") (customPrice.toDoubleOrNull() ?: 0.0) else (prices[type] ?: 0.0)
    val pricePerSqFt = basePrice + (swatches[swatch] ?: 0.0)

    var materialTotal = area * pricePerSqFt * q
    val motorCost = if (motorized) 5000.0 * q else 0.0
    val installation = 250.0 * q

    val grandTotal = materialTotal + motorCost + installation

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = width,
                onValueChange = { width = it },
                label = { Text("Width (ft)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Height (ft)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = qty,
                onValueChange = { qty = it },
                label = { Text("Qty", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(0.8f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("BLINDS TYPE", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        var typeExpanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .clickable { typeExpanded = true }
                .padding(16.dp)
        ) {
            Text(type.uppercase(), color = InkColor)
            DropdownMenu(expanded = typeExpanded, onDismissRequest = { typeExpanded = false }) {
                prices.keys.forEach { p ->
                    DropdownMenuItem(
                        text = { Text(p) },
                        onClick = {
                            type = p
                            typeExpanded = false
                        }
                    )
                }
            }
        }

        AnimatedVisibility(visible = type == "Custom") {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedTextField(
                    value = customPrice,
                    onValueChange = { customPrice = it },
                    label = { Text("Custom Price (per sq ft)", color = Color.Gray) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("MATERIAL SWATCH", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            swatches.keys.chunked(2).forEach { pair ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pair.forEach { sw ->
                        val isSelected = swatch == sw
                        val charge = swatches[sw] ?: 0.0
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(if (isSelected) AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                                .border(BorderStroke(1.dp, if (isSelected) AccentColor else GrayBorder))
                                .clickable { swatch = sw }
                                .padding(10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(sw, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = InkColor)
                                Text(if (charge == 0.0) "Base" else "+₹$charge/sf", fontSize = 10.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = motorized,
                onCheckedChange = { motorized = it },
                colors = CheckboxDefaults.colors(checkedColor = AccentColor)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add Motorization (Smart Blinds)", style = MaterialTheme.typography.bodyMedium, color = InkColor)
        }

        Spacer(modifier = Modifier.height(32.dp))

        SummaryWorkspace(
            customerName = customerName,
            labels = listOf(
                "Window Area" to "${String.format("%.2f", area)} sq ft",
                "Price per sq ft" to "₹${String.format("%.2f", pricePerSqFt)}",
                "Material Total ($q blinds)" to "₹${String.format("%.2f", materialTotal)}",
                "Motorization Cost" to "₹${String.format("%.2f", motorCost)}",
                "Installation" to "₹${String.format("%.2f", installation)}"
            ),
            grandTotal = grandTotal
        )
    }
}

@Composable
fun CurtainsCalc(customerName: String, onHelp: () -> Unit) {
    var width by remember { mutableStateOf("6") }
    var height by remember { mutableStateOf("7") }
    var unit by remember { mutableStateOf("ft") }
    var type by remember { mutableStateOf("Premium") }
    var layer by remember { mutableStateOf("Single") }
    var customPrice by remember { mutableStateOf("") }

    val prices = mapOf(
        "Premium" to 300.0,
        "Blackout" to 450.0,
        "Sheer" to 250.0,
        "Main Curtains" to 350.0,
        "Custom" to 0.0
    )

    val w = width.toDoubleOrNull() ?: 0.0
    val h = height.toDoubleOrNull() ?: 0.0

    val widthInches = if (unit == "ft") w * 12.0 else w
    val heightInches = if (unit == "ft") h * 12.0 else h

    // 1 piece of standard 48" fabric covers 20 inches of window width after pleating
    val pieces = ceil(widthInches / 20.0).toInt()

    // Add 13 inches to curtain height for hems/headings
    val pieceHeightInches = heightInches + 13.0

    // Total fabric needed in inches, then convert to meters (1 meter = 39.3701 inches)
    val fabricNeeded = (pieces * pieceHeightInches) / 39.3701

    val pricePerMeter = if (type == "Custom") (customPrice.toDoubleOrNull() ?: 0.0) else (prices[type] ?: 0.0)
    var materialTotal = fabricNeeded * pricePerMeter

    var layerAddon = 0.0
    if (layer == "Double (Sheer + Main)") {
        layerAddon = fabricNeeded * (prices["Sheer"] ?: 0.0)
        materialTotal += layerAddon
    }

    val installation = 250.0
    val grandTotal = materialTotal + installation

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(if (unit == "ft") AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                    .border(BorderStroke(1.dp, if (unit == "ft") AccentColor else GrayBorder))
                    .clickable { unit = "ft" }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("FEET", color = InkColor, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(if (unit == "inches") AccentColor.copy(alpha = 0.1f) else Color.Transparent)
                    .border(BorderStroke(1.dp, if (unit == "inches") AccentColor else GrayBorder))
                    .clickable { unit = "inches" }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("INCHES", color = InkColor, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = width,
                onValueChange = { width = it },
                label = { Text("Width ($unit)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Height ($unit)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("CURTAINS TYPE", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        var typeExpanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .clickable { typeExpanded = true }
                .padding(16.dp)
        ) {
            Text(type.uppercase(), color = InkColor)
            DropdownMenu(expanded = typeExpanded, onDismissRequest = { typeExpanded = false }) {
                prices.keys.forEach { p ->
                    DropdownMenuItem(
                        text = { Text(p) },
                        onClick = {
                            type = p
                            typeExpanded = false
                        }
                    )
                }
            }
        }

        AnimatedVisibility(visible = type == "Custom") {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedTextField(
                    value = customPrice,
                    onValueChange = { customPrice = it },
                    label = { Text("Custom Price (per meter)", color = Color.Gray) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("LAYERS", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        var layerExpanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .clickable { layerExpanded = true }
                .padding(16.dp)
        ) {
            Text(layer.uppercase(), color = InkColor)
            DropdownMenu(expanded = layerExpanded, onDismissRequest = { layerExpanded = false }) {
                DropdownMenuItem(text = { Text("Single Layer") }, onClick = { layer = "Single"; layerExpanded = false })
                DropdownMenuItem(text = { Text("Double (Sheer + Main)") }, onClick = { layer = "Double (Sheer + Main)"; layerExpanded = false })
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        SummaryWorkspace(
            customerName = customerName,
            labels = listOf(
                "Fabric Needed ($pieces pieces)" to "${String.format("%.2f", fabricNeeded)} meters",
                "Price per meter" to "₹${String.format("%.2f", pricePerMeter)}",
                "Material Total" to "₹${String.format("%.2f", materialTotal)}",
                "Sheer Add-on" to "₹${String.format("%.2f", layerAddon)}",
                "Installation" to "₹${String.format("%.2f", installation)}"
            ),
            grandTotal = grandTotal
        )
    }
}

@Composable
fun MeshDoorsCalc(customerName: String, onHelp: () -> Unit) {
    var width by remember { mutableStateOf("4") }
    var height by remember { mutableStateOf("7") }
    var qty by remember { mutableStateOf("1") }
    var type by remember { mutableStateOf("Magnetic Mesh") }
    var customPrice by remember { mutableStateOf("") }

    val prices = mapOf(
        "Magnetic Mesh" to 550.0,
        "Sliding Mesh" to 360.0,
        "Security Mesh" to 4000.0,
        "Metal Mesh Door" to 675.0,
        "Custom" to 0.0
    )

    val w = width.toDoubleOrNull() ?: 0.0
    val h = height.toDoubleOrNull() ?: 0.0
    val q = qty.toIntOrNull() ?: 1

    val area = w * h
    val basePrice = if (type == "Custom") (customPrice.toDoubleOrNull() ?: 0.0) else (prices[type] ?: 0.0)

    val materialTotal = area * basePrice * q
    val installation = 550.0 * q
    val grandTotal = materialTotal + installation

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = width,
                onValueChange = { width = it },
                label = { Text("Width (ft)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Height (ft)", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
            OutlinedTextField(
                value = qty,
                onValueChange = { qty = it },
                label = { Text("Qty", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(0.8f),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("MESH TYPE", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        var typeExpanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, GrayBorder))
                .clickable { typeExpanded = true }
                .padding(16.dp)
        ) {
            Text(type.uppercase(), color = InkColor)
            DropdownMenu(expanded = typeExpanded, onDismissRequest = { typeExpanded = false }) {
                prices.keys.forEach { p ->
                    DropdownMenuItem(
                        text = { Text(p) },
                        onClick = {
                            type = p
                            typeExpanded = false
                        }
                    )
                }
            }
        }

        AnimatedVisibility(visible = type == "Custom") {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedTextField(
                    value = customPrice,
                    onValueChange = { customPrice = it },
                    label = { Text("Custom Price (per sq ft)", color = Color.Gray) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        SummaryWorkspace(
            customerName = customerName,
            labels = listOf(
                "Doors Area" to "${String.format("%.2f", area)} sq ft",
                "Price per sq ft" to "₹${String.format("%.2f", basePrice)}",
                "Material Total" to "₹${String.format("%.2f", materialTotal)}",
                "Installation" to "₹${String.format("%.2f", installation)}"
            ),
            grandTotal = grandTotal
        )
    }
}

@Composable
fun SummaryWorkspace(
    customerName: String,
    labels: List<Pair<String, String>>,
    grandTotal: Double
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(BorderStroke(1.dp, GrayBorder))
            .background(GrayBg)
            .padding(20.dp)
    ) {
        Text(
            text = "ESTIMATE SUMMARY",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (customerName.isNotBlank()) {
            Column(modifier = Modifier.padding(bottom = 16.dp)) {
                Text("CUSTOMER", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                Text(customerName.uppercase(), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Divider(color = GrayBorder, modifier = Modifier.padding(top = 8.dp))
            }
        }

        labels.forEach { labelPair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(labelPair.first, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Text(labelPair.second, style = MaterialTheme.typography.bodyMedium, color = InkColor, fontWeight = FontWeight.Bold)
            }
        }

        Divider(color = GrayBorder, modifier = Modifier.padding(vertical = 12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("GRAND TOTAL", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = InkColor)
            Text(
                text = "₹${String.format("%.2f", grandTotal)}",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 22.sp,
                color = AccentColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
