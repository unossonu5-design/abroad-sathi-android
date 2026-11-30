package com.abroadsathi.app.data

import com.abroadsathi.app.calculator.Verdict
import com.abroadsathi.app.calculator.WarningCode

enum class AppLocale { NE, EN }

object Strings {
    fun appName(l: AppLocale) = if (l == AppLocale.NE) "अब्रोड साथी" else "Abroad Sathi"
    fun tagline(l: AppLocale) = if (l == AppLocale.NE) {
        "Japan जाने अगाडि, साँच्चै थाहा पाऊ।"
    } else {
        "Know the truth before you go to Japan."
    }
    fun heroSubtitle(l: AppLocale) = if (l == AppLocale.NE) {
        "वास्तविक खर्च गणना गर्नुहोस्, ऋण तिर्न सकिन्छ कि हेर्नुहोस्, प्रमाणित consultancy समीक्षा पढ्नुहोस् र कागजात तयार गर्नुहोस्।"
    } else {
        "Calculate your real expenses, check loan repayment reality, read verified consultant reviews, and track visa documents offline."
    }

    fun navHome(l: AppLocale) = if (l == AppLocale.NE) "गृह" else "Home"
    fun navCalculator(l: AppLocale) = if (l == AppLocale.NE) "हिसाब" else "Calc"
    fun navConsultants(l: AppLocale) = if (l == AppLocale.NE) "समीक्षा" else "Reviews"
    fun navChecklist(l: AppLocale) = if (l == AppLocale.NE) "चेकलिस्ट" else "Checklist"
    fun navCommunity(l: AppLocale) = if (l == AppLocale.NE) "समुदाय" else "Community"

    fun langToggle(l: AppLocale) = if (l == AppLocale.NE) "EN" else "नेपाली"

    fun warningText(code: WarningCode, l: AppLocale): String = when (code) {
        WarningCode.HOURS_OVER_LIMIT -> if (l == AppLocale.NE)
            "Student visa मा हप्ताको २८ घण्टा भन्दा बढी काम गर्न मिल्दैन। Visa रद्द हुने जोखिम!"
        else "Working over 28 hrs/week is illegal on a student visa. Risk of visa cancellation!"

        WarningCode.UNREALISTIC_SAVINGS -> if (l == AppLocale.NE)
            "मासिक खर्च आम्दानी भन्दा बढी छ। घरबाट पैसा मगाउनु पर्छ।"
        else "Monthly expenses exceed income. You will need money from home."

        WarningCode.HIGH_CONSULTANT_FEE -> if (l == AppLocale.NE)
            "Consultancy शुल्क औसत भन्दा बढी छ। Itemised रसिद माग्नुहोस्।"
        else "Consultant fee is above average. Ask for an itemised receipt."

        WarningCode.SECOND_YEAR_SHORTFALL -> if (l == AppLocale.NE)
            "पहिलो वर्षको बचतले दोस्रो वर्षको Tuition पुग्दैन।"
        else "First-year savings will not cover second-year tuition."

        WarningCode.NO_PART_TIME_INCOME -> if (l == AppLocale.NE)
            "Part-time आम्दानी शून्य राखिएको छ।"
        else "No part-time income entered."

        WarningCode.LOAN_REPAYMENT_SLOW -> if (l == AppLocale.NE)
            "ऋण तिर्न ४८ महिना भन्दा बढी लाग्छ।"
        else "Loan repayment takes over 48 months."

        WarningCode.HIGH_LOAN_AMOUNT -> if (l == AppLocale.NE)
            "ऋण रकम कुल अनुमानित खर्च भन्दा बढी छ।"
        else "Loan amount exceeds total estimated course cost."
    }

    fun verdictTitle(v: Verdict, l: AppLocale): String = when (v) {
        Verdict.GREEN -> if (l == AppLocale.NE) "🟢 राम्रो अवस्था — २४ महिना भित्र ऋण तिर्न सकिन्छ"
        else "🟢 Manageable — repayable within 24 months"
        Verdict.YELLOW -> if (l == AppLocale.NE) "🟡 सम्भव छ, तर २४–४८ महिना लाग्न सक्छ"
        else "🟡 Tight — repayment takes 24–48 months"
        Verdict.RED -> if (l == AppLocale.NE) "🔴 उच्च जोखिम — ऋण तिर्न कठिन वा असम्भव छ"
        else "🔴 High Risk — repayment exceeds 48 months or impossible"
    }
}
