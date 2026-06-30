package com.example.myapplication.ui.report

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.example.myapplication.model.ProductionExtras
import com.example.myapplication.util.TimeFormatter
import com.google.android.material.button.MaterialButton
import java.util.Locale
import kotlin.math.abs

class ReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        val lineId = intent.getStringExtra(ProductionExtras.LINE_ID).orEmpty()
        val operatorId = intent.getStringExtra(ProductionExtras.OPERATOR_ID).orEmpty()
        val pieceCount = intent.getIntExtra(ProductionExtras.PIECE_COUNT, 0)
        val totalTimeMillis = intent.getLongExtra(ProductionExtras.TOTAL_TIME_MILLIS, 0L)
        val taktTimeMillis = intent.getLongExtra(ProductionExtras.TAKT_TIME_MILLIS, 0L)

        findViewById<TextView>(R.id.tvLineValue).text = lineId.uppercase(Locale.getDefault())
        findViewById<TextView>(R.id.tvOperatorValue).text = operatorId.uppercase(Locale.getDefault())
        findViewById<TextView>(R.id.tvPiecesValue).text = abs(pieceCount).toString()
        findViewById<TextView>(R.id.tvTotalTimeValue).text = TimeFormatter.formatMinutesSeconds(totalTimeMillis)
        findViewById<TextView>(R.id.tvTaktTimeValue).text = TimeFormatter.formatTaktTimeSeconds(taktTimeMillis)

        findViewById<MaterialButton>(R.id.btnNewProduction).setOnClickListener {
            finish()
        }
    }
}
