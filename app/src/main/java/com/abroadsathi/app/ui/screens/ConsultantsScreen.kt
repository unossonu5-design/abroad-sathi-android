package com.abroadsathi.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abroadsathi.app.calculator.Formatters
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.ConsultantProfile
import com.abroadsathi.app.data.SampleData
import com.abroadsathi.app.ui.theme.EmeraldLight
import com.abroadsathi.app.ui.theme.EmeraldPrimary

@Composable
fun ConsultantsScreen(locale: AppLocale) {
    val isNe = locale == AppLocale.NE
    var query by remember { mutableStateOf("") }
    var verifiedOnly by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<ConsultantProfile?>(null) }

    val filtered = SampleData.consultants.filter { c ->
        val matchesQ = c.name.contains(query, ignoreCase = true) || c.city.contains(query, ignoreCase = true)
        val matchesV = !verifiedOnly || c.verified
        matchesQ && matchesV
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (isNe) "Consultancy समीक्षा" else "Consultant Reviews",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Surface(
            color = EmeraldLight,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isNe) "नियम: पैसा तिरेका विज्ञापनले कहिल्यै रेटिङ वा क्रमबद्धता बदल्दैन।"
                else "Transparency rule: Paid listings never influence ratings or sort order.",
                fontSize = 12.sp,
                modifier = Modifier.padding(12.dp)
            )
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            placeholder = { Text(if (isNe) "Consultancy वा शहर खोज्नुहोस्..." else "Search consultant or city...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = verifiedOnly, onCheckedChange = { verifiedOnly = it })
            Text(if (isNe) "प्रमाणित (Verified) मात्र" else "Verified only", fontSize = 13.sp)
        }

        filtered.forEach { c ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selected = c }
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(c.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        if (c.verified) {
                            Icon(Icons.Default.Verified, contentDescription = "Verified", tint = EmeraldPrimary)
                        }
                    }
                    Text(c.city, fontSize = 12.sp, color = Color(0xFF6B7280))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("${c.avgRating} (${c.reviewCount})", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = (if (isNe) "औसत शुल्क: " else "Median fee: ") + Formatters.formatNPR(c.medianFeeNPR.toDouble()),
                            fontSize = 12.sp,
                            color = Color(0xFF4B5563)
                        )
                    }
                }
            }
        }
    }

    selected?.let { c ->
        AlertDialog(
            onDismissRequest = { selected = null },
            title = { Text(c.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(c.city, fontSize = 12.sp, color = Color(0xFF6B7280))
                    Text("${if (isNe) "शुल्क" else "Fees"}: ${c.feesRating}/5 | Refund: ${c.refundRating}/5", fontSize = 12.sp)
                    Text("${if (isNe) "कागजात" else "Docs"}: ${c.docsRating}/5 | ${if (isNe) "इमान्दारिता" else "Honesty"}: ${c.honestyRating}/5", fontSize = 12.sp)
                    HorizontalDivider()
                    c.sampleReviews.forEach { rev ->
                        Text("${rev.school} (${rev.intake})", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text(rev.comment, fontSize = 13.sp)
                        rev.consultantReply?.let { reply ->
                            Text(
                                text = (if (isNe) "जवाफ: " else "Reply: ") + reply,
                                fontSize = 12.sp,
                                color = EmeraldPrimary
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selected = null }) {
                    Text(if (isNe) "बन्द गर्नुहोस्" else "Close")
                }
            }
        )
    }
}
