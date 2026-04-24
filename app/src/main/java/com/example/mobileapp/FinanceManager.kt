package com.example.mobileapp

class FinanceManager {
    fun calculateTotalExpenses(rent: Double, food: Double): Double {
        return rent + food
    }

    fun calculateSavings(income: Double): Double{
        val lastNameLetters = 7
        val birthMonth = 4
        val precent = (lastNameLetters + birthMonth).toDouble()
        return income * (precent / 100)
    }

    fun calculateRemainingBalance(income: Double, expenses: Double): Double {
        return income - expenses
    }
}