package com.example.simplecalculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    // UI Components
    private lateinit var tvResult: TextView
    private lateinit var etInput: EditText

    // Variables
    private var operand1: Double = 0.0
    private var operand2: Double = 0.0
    private var operator: String = ""
    private var isNewOperation: Boolean = true

    // Calculator Logic
    private val calculator = CalculatorLogic()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        tvResult = findViewById(R.id.tvResult)
        etInput = findViewById(R.id.etInput)
    }

    private fun setupClickListeners() {
        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                onNumberClick(it as Button)
            }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }

        // Special buttons
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }
        findViewById<Button>(R.id.btnPercentage).setOnClickListener { onPercentageClick() }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { onDecimalClick() }
        findViewById<Button>(R.id.btnBackspace).setOnClickListener { onBackspaceClick() }
    }

    private fun onNumberClick(button: Button) {
        if (isNewOperation) {
            etInput.setText("")
            isNewOperation = false
        }
        etInput.append(button.text)
    }

    private fun onOperatorClick(op: String) {
        val currentInput = etInput.text.toString()
        if (currentInput.isNotEmpty()) {
            operand1 = currentInput.toDouble()
            operator = op
            isNewOperation = true
            tvResult.text = "$operand1 $operator"
        } else {
            Toast.makeText(this, "Enter a number first", Toast.LENGTH_SHORT).show()
        }
    }

    private fun onEqualsClick() {
        val currentInput = etInput.text.toString()
        if (currentInput.isNotEmpty() && operator.isNotEmpty()) {
            operand2 = currentInput.toDouble()
            val result = calculator.calculate(operand1, operand2, operator)

            if (result.isNaN()) {
                etInput.setText("Error")
                Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
            } else {
                val formattedResult = calculator.formatResult(result)
                etInput.setText(formattedResult)
                tvResult.text = "$operand1 $operator $operand2 ="
            }

            isNewOperation = true
            operator = ""
        }
    }

    private fun onClearClick() {
        etInput.setText("")
        tvResult.setText("")
        operand1 = 0.0
        operand2 = 0.0
        operator = ""
        isNewOperation = true
    }

    private fun onPercentageClick() {
        val currentInput = etInput.text.toString()
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toDouble()
            val percentage = calculator.calculatePercentage(value)
            etInput.setText(calculator.formatResult(percentage))
        }
    }

    private fun onDecimalClick() {
        val currentInput = etInput.text.toString()
        if (!currentInput.contains(".")) {
            if (isNewOperation) {
                etInput.setText("0.")
                isNewOperation = false
            } else {
                etInput.append(".")
            }
        }
    }

    private fun onBackspaceClick() {
        val currentInput = etInput.text.toString()
        if (currentInput.isNotEmpty()) {
            etInput.setText(currentInput.dropLast(1))
            if (etInput.text.toString().isEmpty()) {
                etInput.setText("")
            }
        }
    }
}