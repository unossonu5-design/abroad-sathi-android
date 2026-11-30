package com.abroadsathi.app.calculator

import kotlin.math.ln

object CalculatorDefaults {
    const val PHONE_INTERNET_JPY = 5_000.0
    const val HEALTH_INSURANCE_JPY = 1_500.0
    const val PENSION_JPY = 16_520.0
    const val MISC_JPY = 5_000.0

    const val DEPOSIT_KEY_MONEY_JPY = 150_000.0
    const val FURNITURE_JPY = 30_000.0
    const val BEDDING_JPY = 10_000.0

    const val MEDIAN_CONSULTANT_FEE_NPR = 200_000.0
}

object CalculatorEngine {
    fun calculateJapanCost(inputs: CalculatorInputs): CalculatorResult {
        val totalUpfrontNPR =
            inputs.tuitionJPY * inputs.exchangeRate +
                inputs.consultantFeeNPR +
                inputs.visaApplicationFeeNPR +
                inputs.otherUpfrontNPR +
                inputs.airfareNPR +
                inputs.insuranceNPR

        val firstMonthSetupJPY =
            CalculatorDefaults.DEPOSIT_KEY_MONEY_JPY +
                CalculatorDefaults.FURNITURE_JPY +
                CalculatorDefaults.BEDDING_JPY
        val firstMonthSetupNPR = firstMonthSetupJPY * inputs.exchangeRate

        val totalMonthlyJPY =
            inputs.rentJPY +
                inputs.livingExpensesJPY +
                CalculatorDefaults.PHONE_INTERNET_JPY +
                CalculatorDefaults.HEALTH_INSURANCE_JPY +
                CalculatorDefaults.PENSION_JPY +
                CalculatorDefaults.MISC_JPY
        val totalMonthlyNPR = totalMonthlyJPY * inputs.exchangeRate

        val monthlyIncomeJPY = inputs.workHoursPerWeek * inputs.hourlyWageJPY * 4.3
        val monthlyIncomeNPR = monthlyIncomeJPY * inputs.exchangeRate

        val monthlySavingsJPY = monthlyIncomeJPY - totalMonthlyJPY
        val monthlySavingsNPR = monthlySavingsJPY * inputs.exchangeRate

        val totalCourseCostNPR =
            totalUpfrontNPR +
                firstMonthSetupNPR +
                totalMonthlyJPY * inputs.courseDurationMonths * inputs.exchangeRate

        val monthlyLoanInterestNPR =
            inputs.loanAmountNPR * (inputs.loanInterestRatePct / 100.0 / 12.0)

        val firstYearSavingsNPR = monthlySavingsNPR * 12.0
        val secondYearTuitionNPR = inputs.tuitionJPY * inputs.exchangeRate
        val secondYearCovered = firstYearSavingsNPR >= secondYearTuitionNPR
        val secondYearShortfallNPR = if (secondYearCovered) 0.0 else secondYearTuitionNPR - firstYearSavingsNPR

        val monthsToRepay: Double? = when {
            inputs.loanAmountNPR == 0.0 -> 0.0
            monthlySavingsNPR <= monthlyLoanInterestNPR -> null
            inputs.loanInterestRatePct == 0.0 -> inputs.loanAmountNPR / monthlySavingsNPR
            else -> {
                val r = inputs.loanInterestRatePct / 100.0 / 12.0
                val p = inputs.loanAmountNPR
                val a = monthlySavingsNPR
                -ln(1.0 - (r * p) / a) / ln(1.0 + r)
            }
        }

        val verdict = when {
            monthsToRepay == null -> Verdict.RED
            monthsToRepay < 24.0 -> Verdict.GREEN
            monthsToRepay <= 48.0 -> Verdict.YELLOW
            else -> Verdict.RED
        }

        val warnings = mutableListOf<WarningCode>()
        if (inputs.workHoursPerWeek > 28.0) warnings.add(WarningCode.HOURS_OVER_LIMIT)
        if (monthlySavingsJPY < 0.0) warnings.add(WarningCode.UNREALISTIC_SAVINGS)
        if (inputs.consultantFeeNPR > 1.3 * CalculatorDefaults.MEDIAN_CONSULTANT_FEE_NPR) {
            warnings.add(WarningCode.HIGH_CONSULTANT_FEE)
        }
        if (!secondYearCovered && inputs.courseDurationMonths > 12) {
            warnings.add(WarningCode.SECOND_YEAR_SHORTFALL)
        }
        if (inputs.workHoursPerWeek == 0.0) warnings.add(WarningCode.NO_PART_TIME_INCOME)
        if (monthsToRepay != null && monthsToRepay > 48.0) warnings.add(WarningCode.LOAN_REPAYMENT_SLOW)
        if (inputs.loanAmountNPR > totalCourseCostNPR) warnings.add(WarningCode.HIGH_LOAN_AMOUNT)

        return CalculatorResult(
            totalUpfrontNPR = totalUpfrontNPR,
            firstMonthSetupJPY = firstMonthSetupJPY,
            firstMonthSetupNPR = firstMonthSetupNPR,
            totalMonthlyJPY = totalMonthlyJPY,
            totalMonthlyNPR = totalMonthlyNPR,
            monthlyIncomeJPY = monthlyIncomeJPY,
            monthlyIncomeNPR = monthlyIncomeNPR,
            monthlySavingsJPY = monthlySavingsJPY,
            monthlySavingsNPR = monthlySavingsNPR,
            totalCourseCostNPR = totalCourseCostNPR,
            monthlyLoanInterestNPR = monthlyLoanInterestNPR,
            monthsToRepay = monthsToRepay,
            firstYearSavingsNPR = firstYearSavingsNPR,
            secondYearTuitionNPR = secondYearTuitionNPR,
            secondYearCovered = secondYearCovered,
            secondYearShortfallNPR = secondYearShortfallNPR,
            verdict = verdict,
            warnings = warnings
        )
    }
}
