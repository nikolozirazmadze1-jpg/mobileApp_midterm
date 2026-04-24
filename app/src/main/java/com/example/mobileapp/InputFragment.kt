package com.example.mobileapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.mobileapp.databinding.FragmentInputBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [InputFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class InputFragment : Fragment(R.layout.fragment_input) {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null



    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentInputBinding.bind(view)

        binding.nrButtonCalculate.setOnClickListener {
            val income = binding.nrEditTextIncome.text.toString().toDoubleOrNull() ?: 0.0
            val rent = binding.nrEditTextRent.text.toString().toDoubleOrNull() ?: 0.0
            val meal = binding.nrEditTextMeal3.text.toString().toDoubleOrNull() ?: 0.0


            val bundle = Bundle().apply {
                putDouble("income", income)
                putDouble("rent", rent)
                putDouble("meal", meal)
            }


            val resultFragment = ResultFragment()
            resultFragment.arguments = bundle


            parentFragmentManager.beginTransaction()
                .replace(R.id.nr_fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}