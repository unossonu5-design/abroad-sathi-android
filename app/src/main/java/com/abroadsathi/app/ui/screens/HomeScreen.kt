package com.abroadsathi.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.Strings
import com.abroadsathi.app.ui.theme.EmeraldDark
import com.abroadsathi.app.ui.theme.EmeraldPrimary

@Composable
fun HomeScreen(
    locale: AppLocale,
    onNavigate: (String) -> Unit
) {
    val isNe = locale == AppLocale.NE
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.linearGradient(listOf(EmeraldDark, EmeraldPrimary))
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                color = Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = if (isNe) "नेपाली विद्यार्थीहरूको लागि नि:शुल्क" else "Free guide for Nepali students",
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Text(
                text = Strings.tagline(locale),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 32.sp
            )

            Text(
                text = Strings.heroSubtitle(locale),
                color = Color.White.copy(alpha = 0.92f),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Button(
                onClick = { onNavigate("calculator") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = EmeraldDark
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Calculate, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isNe) "खर्च गणना गर्नुहोस्" else "Calculate Real Cost",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Quick Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatChip(
                text = if (isNe) "१२०+ विद्यार्थी तथ्यांक" else "120+ Student Data",
                modifier = Modifier.weight(1f)
            )
            StatChip(
                text = if (isNe) "अफलाइन पनि चल्छ" else "Works Offline",
                icon = Icons.Default.WifiOff,
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = if (isNe) "मुख्य सुविधाहरू" else "What You Can Do",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        ActionCard(
            icon = Icons.Default.Calculate,
            title = if (isNe) "वास्तविक खर्च र ऋण क्याल्कुलेटर" else "Real Cost & Loan Calculator",
            subtitle = if (isNe) "नेपालको शुल्कदेखि जापानको भाडा र पार्ट-टाइम आम्दानीसम्म" else "Upfront Nepal costs, Japan rent, pension & loan payoff",
            onClick = { onNavigate("calculator") }
        )

        ActionCard(
            icon = Icons.Default.Star,
            title = if (isNe) "प्रमाणित Consultancy समीक्षा" else "Verified Consultant Reviews",
            subtitle = if (isNe) "पैसा तिरेका विज्ञापनले रेटिङ बदल्दैन" else "Proof-checked reviews — paid listings never affect rank",
            onClick = { onNavigate("consultants") }
        )

        ActionCard(
            icon = Icons.Default.CheckCircle,
            title = if (isNe) "अफलाइन कागजात चेकलिस्ट" else "Offline Document Checklist",
            subtitle = if (isNe) "इन्टरनेट बिना नै Visa कागजात टिक लगाउनुहोस्" else "Track all 14 Japan visa documents locally",
            onClick = { onNavigate("checklist") }
        )
    }
}

@Composable
private fun StatChip(
    text: String,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        tonalElevation = 1.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE5E7EB))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = EmeraldPrimary, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(text = text, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun ActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE5E7EB))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = EmeraldPrimary.copy(alpha = 0.12f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = EmeraldPrimary)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(2.dp))
                Text(text = subtitle, fontSize = 12.sp, color = Color(0xFF4B5563))
            }
        }
    }
}
