package com.shunmugawalls.app.ui.pages

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shunmugawalls.app.ui.components.ChatbotDialog
import com.shunmugawalls.app.ui.theme.AccentColor
import com.shunmugawalls.app.ui.theme.InkColor
import com.shunmugawalls.app.ui.theme.BgColor
import com.shunmugawalls.app.ui.theme.GrayBg
import com.shunmugawalls.app.ui.theme.GrayBorder
import java.io.File
import java.io.FileOutputStream

@Composable
fun BookingScreen() {
    val context = LocalContext.current
    var isSubmitted by remember { mutableStateOf(false) }

    // Form inputs
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var mapsLink by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var measurements by remember { mutableStateOf("") }

    // Chatbot state
    var isChatOpen by remember { mutableStateOf(false) }

    if (isSubmitted) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(GrayBg, shape = androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = InkColor,
                    modifier = Modifier.size(48.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "BOOKING RECEIVED",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Thank you for choosing Shunmuga Walls. Your request has been sent to our team. We will contact you shortly to confirm your appointment.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    // Generate native PDF Document and save to Downloads
                    generateAndSavePdf(context, name, phone, email, address, service, date, time, measurements)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = InkColor, contentColor = Color.White),
                shape = RoundedCornerShape(4.dp)
            ) {
                Icon(imageVector = Icons.Default.FileDownload, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("DOWNLOAD PDF SUMMARY", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    isSubmitted = false
                    // Reset fields
                    name = ""; phone = ""; email = ""; address = ""; mapsLink = ""; service = ""; date = ""; time = ""; measurements = ""
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = InkColor),
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, InkColor)
            ) {
                Text("BOOK ANOTHER SERVICE", fontWeight = FontWeight.Bold)
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp)
        ) {
            Text(
                text = "BOOK APPOINTMENT",
                style = MaterialTheme.typography.displayLarge,
                color = InkColor,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Schedule a consultation or installation with our experts.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                lineHeight = 22.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Form container
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, GrayBorder))
                    .padding(20.dp)
            ) {
                Text("CONTACT DETAILS", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name", color = Color.Gray) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number", color = Color.Gray) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address", color = Color.Gray) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = GrayBorder)
                Spacer(modifier = Modifier.height(24.dp))

                Text("LOCATION", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 16.dp))

                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = { Text("Full Address", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = mapsLink,
                    onValueChange = { mapsLink = it },
                    label = { Text("Google Maps Link (Optional)", color = Color.Gray) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = GrayBorder)
                Spacer(modifier = Modifier.height(24.dp))

                Text("SERVICE DETAILS", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(bottom = 16.dp))

                OutlinedTextField(
                    value = service,
                    onValueChange = { service = it },
                    label = { Text("Select Service (e.g. PVC Wallpaper, Zebra Blinds)", color = Color.Gray) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Preferred Date", color = Color.Gray) },
                        placeholder = { Text("YYYY-MM-DD") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                    )
                    OutlinedTextField(
                        value = time,
                        onValueChange = { time = it },
                        label = { Text("Preferred Time", color = Color.Gray) },
                        placeholder = { Text("HH:MM AM/PM") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = measurements,
                    onValueChange = { measurements = it },
                    label = { Text("Measurements if known (e.g. 10ft x 12ft)", color = Color.Gray) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentColor, unfocusedBorderColor = GrayBorder)
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        if (name.isBlank() || phone.isBlank() || email.isBlank() || address.isBlank() || service.isBlank()) {
                            Toast.makeText(context, "Please fill in all required fields.", Toast.LENGTH_SHORT).show()
                        } else {
                            isSubmitted = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = InkColor, contentColor = Color.White),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text("SUBMIT BOOKING REQUEST", fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Embedded simple CTA for Chatbot helper
            Button(
                onClick = { isChatOpen = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = InkColor),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text("ASK AI ASSISTANT", fontWeight = FontWeight.Bold)
            }
        }
    }

    if (isChatOpen) {
        ChatbotDialog(onClose = { isChatOpen = false })
    }
}

private fun generateAndSavePdf(
    context: Context,
    name: String,
    phone: String,
    email: String,
    address: String,
    service: String,
    date: String,
    time: String,
    measurements: String
) {
    try {
        val pdfDoc = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 standard size
        val page = pdfDoc.startPage(pageInfo)

        val canvas = page.canvas
        val paint = Paint()

        // Write title
        paint.textSize = 22f
        paint.isFakeBoldText = true
        canvas.drawText("SHUNMUGA WALLS", 40f, 60f, paint)

        paint.textSize = 12f
        paint.isFakeBoldText = false
        paint.color = android.graphics.Color.GRAY
        canvas.drawText("Booking Confirmation Summary", 40f, 85f, paint)

        // Draw separator
        paint.strokeWidth = 1f
        paint.color = android.graphics.Color.LTGRAY
        canvas.drawLine(40f, 100f, 555f, 100f, paint)

        paint.color = android.graphics.Color.BLACK
        var yPos = 130f

        val fields = listOf(
            "Name" to name,
            "Phone" to phone,
            "Email" to email,
            "Address" to address,
            "Service" to service,
            "Date" to date,
            "Time" to time,
            "Measurements" to measurements
        )

        fields.forEach { field ->
            paint.isFakeBoldText = true
            canvas.drawText("${field.first}:", 40f, yPos, paint)
            paint.isFakeBoldText = false
            canvas.drawText(field.second, 180f, yPos, paint)
            yPos += 24f
        }

        canvas.drawLine(40f, yPos + 20f, 555f, yPos + 20f, paint)

        paint.textSize = 10f
        paint.color = android.graphics.Color.GRAY
        canvas.drawText("Thank you for choosing Shunmuga Walls!", 40f, yPos + 50f, paint)

        pdfDoc.finishPage(page)

        // Save file natively
        val downloadsDir = context.getExternalFilesDir(null)
        val file = File(downloadsDir, "Shunmuga_Walls_Booking.pdf")
        val outputStream = FileOutputStream(file)
        pdfDoc.writeTo(outputStream)
        pdfDoc.close()

        Toast.makeText(context, "Saved summary: ${file.absolutePath}", Toast.LENGTH_LONG).show()
    } catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "PDF Generation failed: ${e.message}", Toast.LENGTH_SHORT).show()
    }
}
