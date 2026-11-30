package com.abroadsathi.app.calculator

enum class City(
    val labelNe: String,
    val labelEn: String,
    val rentJPY: Double,
    val livingJPY: Double,
    val hourlyWageJPY: Double,
    val tuitionJPY: Double
) {
    TOKYO("टोकियो (Tokyo)", "Tokyo", 55_000.0, 30_000.0, 1_200.0, 850_000.0),
    OSAKA("ओसाका (Osaka)", "Osaka", 45_000.0, 25_000.0, 1_100.0, 800_000.0),
    FUKUOKA("फुकुओका (Fukuoka)", "Fukuoka", 35_000.0, 22_000.0, 1_000.0, 750_000.0),
    OTHER("अन्य शहर", "Other City", 40_000.0, 24_000.0, 1_050.0, 780_000.0)
}

enum class Verdict { GREEN, YELLOW, RED }

enum class WarningCode {
    HOURS_OVER_LIMIT,
    UNREALISTIC_SAVINGS,
    HIGH_CONSULTANT_FEE,
    SECOND_YEAR_SHORTFALL,
    NO_PART_TIME_INCOME,
    LOAN_REPAYMENT_SLOW,
    HIGH_LOAN_AMOUNT
}

data class CalculatorInputs(
    val city: City = City.TOKYO,
    val courseDurationMonths: Int = 24,
    val tuitionJPY: Double = City.TOKYO.tuitionJPY,
    val consultantFeeNPR: Double = 180_000.0,
    val visaApplicationFeeNPR: Double = 35_000.0,
    val airfareNPR: Double = 60_000.0,
    val insuranceNPR: Double = 20_000.0,
    val otherUpfrontNPR: Double = 25_000.0,
    val rentJPY: Double = City.TOKYO.rentJPY,
    val livingExpensesJPY: Double = City.TOKYO.livingJPY,
    val workHoursPerWeek: Double = 28.0,
    val hourlyWageJPY: Double = City.TOKYO.hourlyWageJPY,
    val loanAmountNPR: Double = 1_000_000.0,
    val loanInterestRatePct: Double = 12.0,
    val exchangeRate: Double = 0.90
)

data class CalculatorResult(
    val totalUpfrontNPR: Double,
    val firstMonthSetupJPY: Double,
    val firstMonthSetupNPR: Double,
    val totalMonthlyJPY: Double,
    val totalMonthlyNPR: Double,
    val monthlyIncomeJPY: Double,
    val monthlyIncomeNPR: Double,
    val monthlySavingsJPY: Double,
    val monthlySavingsNPR: Double,
    val totalCourseCostNPR: Double,
    val monthlyLoanInterestNPR: Double,
    val monthsToRepay: Double?,
    val firstYearSavingsNPR: Double,
    val secondYearTuitionNPR: Double,
    val secondYearCovered: Boolean,
    val secondYearShortfallNPR: Double,
    val verdict: Verdict,
    val warnings: List<WarningCode>
)
