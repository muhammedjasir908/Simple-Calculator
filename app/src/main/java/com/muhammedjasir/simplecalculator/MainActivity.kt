package com.muhammedjasir.simplecalculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.muhammedjasir.simplecalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var calculation = 0.0
    private var lastSelectedOperator: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        appendNumber(binding.oneBtn)
        appendNumber(binding.twoBtn)
        appendNumber(binding.threeBtn)
        appendNumber(binding.fourBtn)
        appendNumber(binding.fiveBtn)
        appendNumber(binding.sixBtn)
        appendNumber(binding.sevenBtn)
        appendNumber(binding.eightBtn)
        appendNumber(binding.nineBtn)
        appendNumber(binding.zeroBtn)

        binding.dotBtn.setOnClickListener { // Added dot button logic for completeness
            if(!binding.mainText.text.contains(".")){
            // If mainText is empty, start with "0."
            if (binding.mainText.text.isEmpty()) {
                binding.mainText.append("0.")
            } else {
                binding.mainText.append(".")
            }
                }
        }

        binding.clearBtn.setOnClickListener {
            binding.mainText.text = ""
            binding.calculationText.text = ""
            lastSelectedOperator = ""
            calculation = 0.0
        }

        binding.backspaceBtn.setOnClickListener {
            val length = binding.mainText.text.length
            if (length > 0) {
                binding.mainText.text = binding.mainText.text.subSequence(0, length - 1)
            }
        }

        appendOperator(binding.modulusBtn)
        appendOperator(binding.divisionBtn)
        appendOperator(binding.addBtn)
        appendOperator(binding.multiplyBtn)
        appendOperator(binding.subtractBtn)

        equalBtnPressed()
    }

    override fun onRestoreInstanceState(
        savedInstanceState: Bundle?,
        persistentState: PersistableBundle?
    ) {
        super.onRestoreInstanceState(savedInstanceState, persistentState)
        calculation = savedInstanceState?.getDouble("calculation") ?: 0.0
        lastSelectedOperator = savedInstanceState?.getString("lastSelectedOperator").toString()
    }

    fun appendNumber(view: View){
        view.setOnClickListener {
            val button = it as Button
            // If the current result is displayed (no pending operator and non-empty calculation text), start a new entry
            if (lastSelectedOperator.isEmpty() && binding.calculationText.text.isEmpty() && calculation != 0.0) {
                binding.mainText.text = button.text
                calculation = 0.0
            } else {
                binding.mainText.append(button.text)
            }
        }
    }

    @SuppressLint("SetTextI18n")
    fun appendOperator(view: View){
        view.setOnClickListener {
            try {
                val button = it as Button
                val numbers = binding.mainText.text

                if (numbers.toString().isEmpty() || numbers.toString() == "."){
                    Toast.makeText(this,"Please enter a number", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val currentNum = numbers.toString()
                val operator = button.text.toString()

                binding.calculationText.text = "$currentNum $operator"

                if(lastSelectedOperator.isEmpty()){
                    binding.mainText.text = currentNum
                    calculation = currentNum.toDouble()
                }else{
                    calculate(lastSelectedOperator,currentNum.toDouble())
                }

                // Prepare for the next number and operator
                // 3. CHANGE: Format calculation text display to remove trailing .0 if possible
                val calcDisplay = if (calculation % 1.0 == 0.0) {
                    calculation.toInt().toString()
                } else {
                    calculation.toString()
                }

                binding.calculationText.text = "$calcDisplay $operator"
                binding.mainText.text = ""
                lastSelectedOperator = operator

            }catch (_ : NumberFormatException) {
                Toast.makeText(this,"Invalid number format", Toast.LENGTH_SHORT).show()
            } catch (_: Exception) { }
        }
    }

    fun equalBtnPressed() {
        binding.equalBtn.setOnClickListener {
            try {
                val currentNum = binding.mainText.text.toString()
                if (currentNum.isNotEmpty() && lastSelectedOperator.isNotEmpty()) {
                    calculate(lastSelectedOperator, currentNum.toDouble())
                    // Display the result: format to remove trailing .0 if it's an integer
                    val resultText = if (calculation % 1.0 == 0.0) {
                        calculation.toInt().toString() // Display as Int if it's a whole number
                    } else {
                        calculation.toString() // Display the full Double value
                    }
                    binding.mainText.text = resultText
                    binding.calculationText.text = ""
                    lastSelectedOperator = ""
                } else if (currentNum.isNotEmpty()) {
                    binding.mainText.text = currentNum
                    binding.calculationText.text = ""
                }
            }catch (_ : NumberFormatException) {
                Toast.makeText(this,"Invalid number format", Toast.LENGTH_SHORT).show()
            } catch (_: Exception) { }
        }
    }

    fun calculate(operator: String,number: Double) {
        when (operator) {
            "+" -> calculation += number

            "-" -> calculation -= number
            "*" -> calculation *= number
            "/" -> {
                // Check for modulus by zero
                if (number != 0.0) {
                    calculation /= number
                } else {
                    Toast.makeText(this,"Error: Division by zero", Toast.LENGTH_SHORT).show()
                    // Set calculation to 0.0 or a special error state
                    calculation = 0.0
                    binding.mainText.text = ""
                    binding.calculationText.text = ""
                    lastSelectedOperator = ""
                }
            }
            "%" -> {
                // Check for modulus by zero
                if (number != 0.0) {
                    calculation %= number.toInt()
                } else {
                    Toast.makeText(this,"Error: Modulus by zero", Toast.LENGTH_SHORT).show()
                    calculation = 0.0
                    binding.mainText.text = ""
                    binding.calculationText.text = ""
                    lastSelectedOperator = ""
                }
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        super.onSaveInstanceState(outState, outPersistentState)
        outState.putDouble("calculation", calculation)
        outState.putString("lastSelectedOperator", lastSelectedOperator)
    }


}