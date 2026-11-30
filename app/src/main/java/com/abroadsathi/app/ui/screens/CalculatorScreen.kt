package com.abroadsathi.app.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abroadsathi.app.calculator.*
import com.abroadsathi.app.data.AppLocale
import com.abroadsathi.app.data.Strings
import com.abroadsathi.app.ui.theme.*

@Composable
fun CalculatorScreen(locale: AppLocale) {
    val isNe = locale == AppLocale.NE
    val context = LocalContext.current

    var step by remember { mutableIntStateOf(1) }
    var city by remember { mutableStateOf(City.TOKYO) }
    var duration by remember { mutableIntStateOf(24) }
    var tuitionStr by remember { mutableStateOf(City.TOKYO.tuitionJPY.toLong().toString()) }
    var consultantFeeStr by remember { mutableStateOf("180000") }
    var visaFeeStr by remember { mutableStateOf("35000") }
    var airfareStr by remember { mutableStateOf("60000") }
    var insuranceStr by remember { mutableStateOf("20000") }
    var otherStr by remember { mutableStateOf("25000") }
    var loanStr by remember { mutableStateOf("1000000") }
    var interestStr by remember { mutableStateOf("12") }
    var rateStr by remember { mutableStateOf("0.90") }
    var rentStr by remember { mutableStateOf(City.TOKYO.rentJPY.toLong().toString()) }
    var livingStr by remember { mutableStateOf(City.TOKYO.livingJPY.toLong().toString()) }
    var hoursStr by remember { mutableStateOf("28") }
    var wageStr by remember { mutableStateOf(City.TOKYO.hourlyWageJPY.toLong().toString()) }

    var result by remember { mutableStateOf<CalculatorResult?>(null) }
    var showLeadDialog by remember { mutableStateOf(false) }
    var unlocked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isNe) "Japan खर्च क्याल्कुलेटर" else "Japan Cost Calculator",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        if (result == null) {
            LinearProgressIndicator(
                progress = { step / 4f },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = EmeraldPrimary
            )
            Text(
                text = if (isNe) "चरण $step / 4" else "Step $step of 4",
                fontSize = 12.sp,
                color = Color(0xFF4B5563)
            )

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (step) {
                        1 -> {
                            Text(
                                text = if (isNe) "कहाँ र कति समय पढ्ने?" else "Where & how long?",
                                fontWeight = FontWeight.Bold, fontSize = 16.sp
                            )
                            Text(
                                text = if (isNe) "शहर छान्नुहोस्" else "Select City",
                                fontSize = 13.sp, fontWeight = FontWeight.Medium
                            )
                            City.entries.forEach { c ->
                                FilterChip(
                                    selected = city == c,
                                    onClick = {
                                        city = c
                                        tuitionStr = c.tuitionJPY.toLong().toString()
                                        rentStr = c.rentJPY.toLong().toString()
                                        livingStr = c.livingJPY.toLong().toString()
                                        wageStr = c.hourlyWageJPY.toLong().toString()
                                    },
                                    label = { Text(if (isNe) c.labelNe else c.labelEn) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            Text(
                                text = if (isNe) "कोर्स अवधि" else "Course Duration",
                                fontSize = 13.sp, fontWeight = FontWeight.Medium
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(12, 18, 24).forEach { m ->
                                    FilterChip(
                                        selected = duration == m,
                                        onClick = { duration = m },
                                        label = { Text(if (isNe) "$m महिना" else "$m mo") },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        2 -> {
                            Text(
                                text = if (isNe) "नेपालमा लाग्ने सुरुवाती खर्च" else "Upfront Costs (Nepal)",
                                fontWeight = FontWeight.Bold, fontSize = 16.sp
                            )
                            NumField(if (isNe) "पहिलो वर्ष Tuition (JPY)" else "1st Year Tuition (JPY)", tuitionStr) { tuitionStr = it }
                            NumField(if (isNe) "Consultancy शुल्क (NPR) — मुख्य लुकाइने खर्च" else "Consultant Fee (NPR) — most hidden cost", consultantFeeStr) { consultantFeeStr = it }
                            NumField(if (isNe) "भाषा कक्षा र Visa (NPR)" else "Language & Visa Fee (NPR)", visaFeeStr) { visaFeeStr = it }
                            NumField(if (isNe) "हवाई टिकट (NPR)" else "Flight Ticket (NPR)", airfareStr) { airfareStr = it }
                            NumField(if (isNe) "बीमा र मेडिकल (NPR)" else "Insurance & Medical (NPR)", insuranceStr) { insuranceStr = it }
                            NumField(if (isNe) "कागजात र अन्य (NPR)" else "Documents & Misc (NPR)", otherStr) { otherStr = it }
                        }

                        3 -> {
                            Text(
                                text = if (isNe) "ऋण र विनिमय दर" else "Loan & Exchange Rate",
                                fontWeight = FontWeight.Bold, fontSize = 16.sp
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(if (isNe) "ऋण रकम (NPR)" else "Loan Amount (NPR)", fontSize = 13.sp)
                                TextButton(onClick = { loanStr = "0" }) {
                                    Text(if (isNe) "आफ्नै खर्च (०)" else "Self-funded (0)")
                                }
                            }
                            NumField(if (isNe) "ऋण रकम (NPR)" else "Loan Amount (NPR)", loanStr) { loanStr = it }
                            NumField(if (isNe) "वार्षिक ब्याज दर (%)" else "Annual Interest (%)", interestStr) { interestStr = it }
                            NumField(if (isNe) "विनिमय दर (NPR per 1 JPY)" else "Exchange Rate (NPR/JPY)", rateStr) { rateStr = it }
                        }

                        4 -> {
                            Text(
                                text = if (isNe) "जापानको बसाइ र काम" else "Living & Part-Time Work",
                                fontWeight = FontWeight.Bold, fontSize = 16.sp
                            )
                            NumField(if (isNe) "मासिक कोठा भाडा (JPY)" else "Monthly Rent (JPY)", rentStr) { rentStr = it }
                            NumField(if (isNe) "खाना र यातायात (JPY)" else "Food & Transport (JPY)", livingStr) { livingStr = it }
                            NumField(if (isNe) "हप्ताको काम घण्टा (सीमा: २८)" else "Hours / Week (Limit: 28)", hoursStr) { hoursStr = it }
                            NumField(if (isNe) "प्रति घण्टा तलब (JPY)" else "Hourly Wage (JPY)", wageStr) { wageStr = it }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (step > 1) {
                            OutlinedButton(
                                onClick = { step-- },
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) {
                                Text(if (isNe) "पछाडि" else "Back")
                            }
                        }
                        Button(
                            onClick = {
                                if (step < 4) {
                                    step++
                                } else {
                                    result = CalculatorEngine.calculateJapanCost(
                                        CalculatorInputs(
                                            city = city,
                                            courseDurationMonths = duration,
                                            tuitionJPY = tuitionStr.toDoubleOrNull() ?: 850_000.0,
                                            consultantFeeNPR = consultantFeeStr.toDoubleOrNull() ?: 0.0,
                                            visaApplicationFeeNPR = visaFeeStr.toDoubleOrNull() ?: 0.0,
                                            airfareNPR = airfareStr.toDoubleOrNull() ?: 0.0,
                                            insuranceNPR = insuranceStr.toDoubleOrNull() ?: 0.0,
                                            otherUpfrontNPR = otherStr.toDoubleOrNull() ?: 0.0,
                                            rentJPY = rentStr.toDoubleOrNull() ?: 55_000.0,
                                            livingExpensesJPY = livingStr.toDoubleOrNull() ?: 30_000.0,
                                            workHoursPerWeek = hoursStr.toDoubleOrNull() ?: 28.0,
                                            hourlyWageJPY = wageStr.toDoubleOrNull() ?: 1_200.0,
                                            loanAmountNPR = loanStr.toDoubleOrNull() ?: 0.0,
                                            loanInterestRatePct = interestStr.toDoubleOrNull() ?: 12.0,
                                            exchangeRate = rateStr.toDoubleOrNull() ?: 0.90
                                        )
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) {
                            Text(
                                if (step < 4) (if (isNe) "अर्को" else "Next")
                                else (if (isNe) "नतिजा हेर्नुहोस्" else "See Result")
                            )
                        }
                    }
                }
            }
        } else {
            val r = result!!
            val (bg, fg) = when (r.verdict) {
                Verdict.GREEN -> EmeraldLight to EmeraldDark
                Verdict.YELLOW -> VerdictYellowBg to VerdictYellow
                Verdict.RED -> VerdictRedBg to VerdictRed
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = bg,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = Strings.verdictTitle(r.verdict, locale),
                    color = fg,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE5E7EB)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ResultRow(if (isNe) "जम्मा कोर्स खर्च" else "Total Course Cost", Formatters.formatNPR(r.totalCourseCostNPR))
                    ResultRow(
                        if (isNe) "ऋण तिर्न लाग्ने समय" else "Months to Repay",
                        if (r.monthsToRepay == 0.0) (if (isNe) "ऋण छैन" else "Self-funded")
                        else Formatters.formatMonths(r.monthsToRepay, isNe)
                    )
                    ResultRow(if (isNe) "मासिक आम्दानी" else "Monthly Income", Formatters.formatJPY(r.monthlyIncomeJPY))
                    ResultRow(if (isNe) "मासिक बचत" else "Monthly Savings", Formatters.formatJPY(r.monthlySavingsJPY))

                    if (unlocked) {
                        HorizontalDivider()
                        ResultRow(if (isNe) "नेपालमा सुरुवाती खर्च" else "Upfront Cost (Nepal)", Formatters.formatNPR(r.totalUpfrontNPR))
                        ResultRow(if (isNe) "पहिलो महिनाको सेटअप" else "1st Month Setup", Formatters.formatNPR(r.firstMonthSetupNPR))
                        ResultRow(if (isNe) "मासिक खर्च (NPR)" else "Monthly Living (NPR)", Formatters.formatNPR(r.totalMonthlyNPR))
                        ResultRow(
                            if (isNe) "दोस्रो वर्ष Tuition" else "2nd Year Tuition",
                            if (r.secondYearCovered) (if (isNe) "बचतबाट पुग्छ ✓" else "Covered ✓")
                            else Formatters.formatNPR(r.secondYearShortfallNPR) + (if (isNe) " कम" else " shortfall")
                        )
                    } else {
                        Button(
                            onClick = { showLeadDialog = true },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text(if (isNe) "पूरा विवरण अनलक गर्नुहोस्" else "Unlock Full Breakdown")
                        }
                    }

                    Text(
                        text = if (isNe) "यो अनुमानित तथ्यांक मात्र हो, आर्थिक सल्लाह होइन।" else "Estimates only, not financial or legal advice.",
                        fontSize = 11.sp,
                        color = Color(0xFF6B7280)
                    )
                }
            }

            r.warnings.forEach { w ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = VerdictYellowBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = VerdictYellow, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(Strings.warningText(w, locale), fontSize = 12.sp, color = Color(0xFF78350F))
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        val shareBody = "${Strings.appName(locale)} — ${Strings.verdictTitle(r.verdict, locale)}\n" +
                            "${if (isNe) "जम्मा खर्च" else "Total Cost"}: ${Formatters.formatNPR(r.totalCourseCostNPR)}\n" +
                            "${if (isNe) "ऋण समय" else "Repay"}: ${Formatters.formatMonths(r.monthsToRepay, isNe)}"
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, shareBody)
                        }
                        context.startActivity(Intent.createChooser(intent, if (isNe) "नतिजा Share गर्नुहोस्" else "Share Result"))
                    },
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (isNe) "Share" else "Share")
                }

                OutlinedButton(
                    onClick = { result = null; step = 1 },
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Text(if (isNe) "फेरि हिसाब" else "Recalculate")
                }
            }
        }
    }

    if (showLeadDialog) {
        var name by remember { mutableStateOf("") }
        var phone by remember { mutableStateOf("") }
        var consent by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showLeadDialog = false },
            title = { Text(if (isNe) "पूरा विवरण अनलक गर्नुहोस्" else "Unlock Full Breakdown") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(if (isNe) "नाम" else "Name") })
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text(if (isNe) "फोन नम्बर" else "Phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = consent, onCheckedChange = { consent = it })
                        Text(if (isNe) "Verified consultancy सँग जोड्नुहोस् (ऐच्छिक)" else "Connect me with verified consultant (optional)", fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (name.isNotBlank() && phone.length >= 7) {
                        unlocked = true
                        showLeadDialog = false
                    }
                }) {
                    Text(if (isNe) "हेर्नुहोस्" else "Unlock")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLeadDialog = false }) {
                    Text(if (isNe) "रद्द" else "Cancel")
                }
            }
        )
    }
}

@Composable
private fun NumField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label, fontSize = 12.sp) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = Color(0xFF4B5563))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
