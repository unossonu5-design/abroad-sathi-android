package com.abroadsathi.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.SampleData

@Composable
fun CommunityScreen(locale: AppLocale) {
    val isNe = locale == AppLocale.NE
    var openFaqId by remember { mutableStateOf<String?>(SampleData.faqs.first().id) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (isNe) "समुदाय र FAQ" else "Community & FAQ",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        SampleData.faqs.forEach { faq ->
            val isOpen = openFaqId == faq.id
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { openFaqId = if (isOpen) null else faq.id }
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (isNe) faq.qNe else faq.qEn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    if (isOpen) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (isNe) faq.aNe else faq.aEn,
                            fontSize = 13.sp,
                            color = Color(0xFF4B5563)
                        )
                    }
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (isNe) "रेटिङ कसरी काम गर्छ?" else "How Our Ratings Work",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = if (isNe)
                        "१. प्रमाणित (रसिद/COE जाँच) समीक्षा मात्र औसत रेटिङमा गनिन्छ।\n२. पैसा तिरेर रेटिङ वा क्रमबद्धता किन्न मिल्दैन।\n३. सबै खर्च अनुमानित मात्र हुन्, कानुनी/वित्तीय सल्लाह होइनन्।"
                    else
                        "1. Only proof-verified reviews count toward ratings.\n2. Paid listings never affect ratings or sort order.\n3. All figures are estimates only, not financial or legal advice.",
                    fontSize = 12.sp,
                    color = Color(0xFF4B5563)
                )
            }
        }
    }
}
