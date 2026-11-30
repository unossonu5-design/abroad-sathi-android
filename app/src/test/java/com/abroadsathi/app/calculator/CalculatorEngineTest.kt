package com.abroadsathi.app.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculatorEngineTest {

    @Test
    fun `tokyo 24 month baseline computes accurately`() {
        val result = CalculatorEngine.calculateJapanCost(CalculatorInputs())
        assertEquals(1_085_000.0, result.totalUpfrontNPR, 0.01)
        assertEquals(190_000.0, result.firstMonthSetupJPY, 0.01)
        assertEquals(113_020.0, result.totalMonthlyJPY, 0.01)
        assertEquals(144_480.0, result.monthlyIncomeJPY, 0.01)
        assertNotNull(result.monthsToRepay)
        assertEquals(Verdict.YELLOW, result.verdict)
    }

    @Test
    fun `self funded returns zero months and green verdict`() {
        val result = CalculatorEngine.calculateJapanCost(CalculatorInputs(loanAmountNPR = 0.0))
        assertEquals(0.0, result.monthsToRepay!!, 0.001)
        assertEquals(Verdict.GREEN, result.verdict)
    }

    @Test
    fun `negative savings returns null months and red verdict`() {
        val result = CalculatorEngine.calculateJapanCost(CalculatorInputs(workHoursPerWeek = 10.0))
        assertTrue(result.monthlySavingsJPY < 0)
        assertNull(result.monthsToRepay)
        assertEquals(Verdict.RED, result.verdict)
        assertTrue(result.warnings.contains(WarningCode.UNREALISTIC_SAVINGS))
    }

    @Test
    fun `hours over 28 triggers HOURS_OVER_LIMIT warning`() {
        val result = CalculatorEngine.calculateJapanCost(CalculatorInputs(workHoursPerWeek = 35.0))
        assertTrue(result.warnings.contains(WarningCode.HOURS_OVER_LIMIT))
    }

    @Test
    fun `high consultant fee triggers warning`() {
        val result = CalculatorEngine.calculateJapanCost(CalculatorInputs(consultantFeeNPR = 300_000.0))
        assertTrue(result.warnings.contains(WarningCode.HIGH_CONSULTANT_FEE))
    }

    @Test
    fun `formatNPR uses Nepali lakh grouping`() {
        assertEquals("रु 15,00,000", Formatters.formatNPR(1_500_000.0))
        assertEquals("रु 500", Formatters.formatNPR(500.0))
    }
}
