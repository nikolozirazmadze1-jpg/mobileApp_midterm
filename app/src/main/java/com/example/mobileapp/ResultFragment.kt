package com.example.mobileapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.mobileapp.databinding.FragmentResultBinding

class ResultFragment : Fragment(R.layout.fragment_result) {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentResultBinding.bind(view)

        val income = arguments?.getDouble("income") ?: 0.0
        val rent = arguments?.getDouble("rent") ?: 0.0
        val meal = arguments?.getDouble("meal") ?: 0.0

        val manager = FinanceManager()
        val totalExpenses = manager.calculateTotalExpenses(rent, meal)
        val balance = manager.calculateRemainingBalance(income, totalExpenses)
        val savings = manager.calculateSavings(income)

        if (income < totalExpenses) {
            binding.nrResultDetails.setTextColor(Color.RED)
        } else {
            binding.nrResultDetails.setTextColor(Color.GREEN)
        }

        binding.nrResultDetails.text = """
            ჯამური ხარჯი: $totalExpenses
            ნაშთი: $balance
            დანაზოგი: $savings
        """.trimIndent()

        binding.nrStudentIdentity.text = "ნიკოლოზ რაზმაძე, 2026 წელი"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}