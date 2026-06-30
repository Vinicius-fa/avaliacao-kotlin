package com.example.myapplication.ui.production

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.example.myapplication.model.ProductionExtras
import com.example.myapplication.ui.report.ReportActivity
import com.example.myapplication.viewmodel.ProductionViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ProductionActivity : AppCompatActivity() {

    private val viewModel: ProductionViewModel by viewModels()

    private lateinit var etLine: TextInputEditText
    private lateinit var etOperator: TextInputEditText
    private lateinit var tvCounter: TextView
    private lateinit var btnStart: MaterialButton
    private lateinit var btnRegister: MaterialButton
    private lateinit var btnFinish: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_production)

        etLine = findViewById(R.id.etLine)
        etOperator = findViewById(R.id.etOperator)
        tvCounter = findViewById(R.id.tvCounter)
        btnStart = findViewById(R.id.btnStart)
        btnRegister = findViewById(R.id.btnRegister)
        btnFinish = findViewById(R.id.btnFinish)

        viewModel.pieceCount.observe(this) { count ->
            tvCounter.text = count.toString()
        }

        viewModel.productionStarted.observe(this) { started ->
            etLine.isEnabled = !started
            etOperator.isEnabled = !started
            btnStart.isEnabled = !started
            btnRegister.isEnabled = started
            btnFinish.isEnabled = started
        }

        btnStart.setOnClickListener { onStartClicked() }
        btnRegister.setOnClickListener { viewModel.registerPiece() }
        btnFinish.setOnClickListener { onFinishClicked() }
    }

    private fun onStartClicked() {
        val line = etLine.text?.toString()?.trim().orEmpty()
        val operator = etOperator.text?.toString()?.trim().orEmpty()

        if (line.isEmpty() || operator.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.startProduction(line, operator)
    }

    private fun onFinishClicked() {
        val record = viewModel.finishProduction()

        val intent = Intent(this, ReportActivity::class.java).apply {
            putExtra(ProductionExtras.LINE_ID, record.lineId)
            putExtra(ProductionExtras.OPERATOR_ID, record.operatorId)
            putExtra(ProductionExtras.PIECE_COUNT, record.pieceCount)
            putExtra(ProductionExtras.TOTAL_TIME_MILLIS, record.totalTimeMillis)
            putExtra(ProductionExtras.TAKT_TIME_MILLIS, record.taktTimeMillis)
        }
        startActivity(intent)
    }
}
