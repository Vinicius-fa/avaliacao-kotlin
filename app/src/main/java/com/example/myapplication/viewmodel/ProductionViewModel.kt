package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.ProductionRecord

class ProductionViewModel : ViewModel() {

    private var lineId: String = ""
    private var operatorId: String = ""
    private var startTimeMillis: Long = 0L

    private val _pieceCount = MutableLiveData(0)
    val pieceCount: LiveData<Int> = _pieceCount

    private val _productionStarted = MutableLiveData(false)
    val productionStarted: LiveData<Boolean> = _productionStarted

    fun startProduction(lineId: String, operatorId: String) {
        this.lineId = lineId
        this.operatorId = operatorId
        this.startTimeMillis = System.currentTimeMillis()
        _pieceCount.value = 0
        _productionStarted.value = true
    }

    fun registerPiece() {
        _pieceCount.value = (_pieceCount.value ?: 0) + 1
    }

    fun finishProduction(): ProductionRecord {
        val totalTimeMillis = System.currentTimeMillis() - startTimeMillis
        val count = _pieceCount.value ?: 0
        val taktTimeMillis = if (count > 0) totalTimeMillis / count else 0L

        return ProductionRecord(
            lineId = lineId,
            operatorId = operatorId,
            pieceCount = count,
            totalTimeMillis = totalTimeMillis,
            taktTimeMillis = taktTimeMillis
        )
    }
}
