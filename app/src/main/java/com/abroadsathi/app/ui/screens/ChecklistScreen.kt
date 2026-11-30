package com.abroadsathi.app.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.SampleData
import com.abroadsathi.app.ui.theme.EmeraldLight
import com.abroadsathi.app.ui.theme.EmeraldPrimary
import com.abroadsathi.app.ui.theme.VerdictYellowBg

@Composable
fun ChecklistScreen(locale: AppLocale) {
    val isNe = locale == AppLocale.NE
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("abroad_sathi_checklist", Context.MODE_PRIVATE) }

    val checkedMap = remember {
        mutableStateMapOf<String, Boolean>().apply {
            SampleData.checklistDocs.forEach { doc ->
                put(doc.id, prefs.getBoolean(doc.id, false))
            }
        }
    }

    val doneCount = SampleData.checklistDocs.count { checkedMap[it.id] == true }
    val totalCount = SampleData.checklistDocs.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (isNe) "Japan Visa कागजात चेकलिस्ट" else "Japan Visa Document Checklist",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Surface(color = VerdictYellowBg, shape = RoundedCornerShape(12.dp)) {
            Text(
                text = if (isNe) "School र Embassy अनुसार कागजात फरक हुन सक्छ — अनिवार्य प्रमाणित गर्नुहोस्।"
                else "Verify with your school/embassy; requirements may change.",
                fontSize = 12.sp,
                modifier = Modifier.padding(12.dp)
            )
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isNe) "$doneCount / $totalCount तयार" else "$doneCount / $totalCount completed",
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(onClick = {
                        prefs.edit().clear().apply()
                        SampleData.checklistDocs.forEach { checkedMap[it.id] = false }
                    }) {
                        Text(if (isNe) "रिसेट" else "Reset")
                    }
                }
                LinearProgressIndicator(
                    progress = { doneCount.toFloat() / totalCount.toFloat() },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = EmeraldPrimary
                )
            }
        }

        SampleData.checklistDocs.forEach { doc ->
            val isChecked = checkedMap[doc.id] == true
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isChecked) EmeraldLight.copy(alpha = 0.5f) else Color.White,
                border = BorderStroke(1.dp, if (isChecked) EmeraldPrimary else Color(0xFFE5E7EB)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val next = !isChecked
                        checkedMap[doc.id] = next
                        prefs.edit().putBoolean(doc.id, next).apply()
                    }
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { next ->
                            checkedMap[doc.id] = next
                            prefs.edit().putBoolean(doc.id, next).apply()
                        }
                    )
                    Column(modifier = Modifier.padding(top = 6.dp)) {
                        Text(
                            text = if (isNe) doc.titleNe else doc.titleEn,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = if (isNe) doc.tipNe else doc.tipEn,
                            fontSize = 12.sp,
                            color = Color(0xFF6B7280)
                        )
                    }
                }
            }
        }
    }
}
