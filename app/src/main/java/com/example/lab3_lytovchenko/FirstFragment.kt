package com.example.lab3_lytovchenko

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class FirstFragment : Fragment(R.layout.fragment_first) {
    private val viewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnOk = view.findViewById<Button>(R.id.btnOk)
        val btnOpen = view.findViewById<Button>(R.id.btnOpenHistory)
        val num1 = view.findViewById<EditText>(R.id.editNum1)
        val num2 = view.findViewById<EditText>(R.id.editNum2)
        val group = view.findViewById<RadioGroup>(R.id.radioGroupOps)

        btnOk.setOnClickListener {
            val s1 = num1.text.toString().trim()
            val s2 = num2.text.toString().trim()
            val checked = group.checkedRadioButtonId

            if (s1.isEmpty() || s2.isEmpty() || checked == -1) {
                Toast.makeText(requireContext(), "Заповніть всі дані!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val val1 = s1.toDoubleOrNull()
            val val2 = s2.toDoubleOrNull()

            if (val1 == null || val2 == null) {
                Toast.makeText(requireContext(), "Введіть коректні числа!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val op: String
            val result: Double

            when (checked) {
                R.id.radioPlus  -> { op = "+"; result = val1 + val2 }
                R.id.radioMinus -> { op = "-"; result = val1 - val2 }
                R.id.radioMul   -> { op = "*"; result = val1 * val2 }
                R.id.radioDiv   -> {
                    if (val2 == 0.0) {
                        Toast.makeText(requireContext(), "Ділення на нуль!", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    op = "/"; result = val1 / val2
                }
                else -> return@setOnClickListener
            }

            val resultString = "$val1 $op $val2 = $result"
            viewModel.resultText.value = "Результат: $result"

            saveToFile(resultString)

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SecondFragment())
                .addToBackStack(null)
                .commit()
        }

        btnOpen.setOnClickListener {
            startActivity(Intent(requireContext(), HistoryActivity::class.java))
        }
    }

    private fun saveToFile(data: String) {
        try {
            requireContext().openFileOutput("history.txt", Context.MODE_APPEND).use { fos ->
                fos.write("$data\n".toByteArray())
            }
            Toast.makeText(requireContext(), "Дані успішно записано!", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Помилка запису: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
