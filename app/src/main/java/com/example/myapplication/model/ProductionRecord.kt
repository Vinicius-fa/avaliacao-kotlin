package com.example.myapplication.model

data class ProductionRecord(
    val lineId: String,
    val operatorId: String,
    val pieceCount: Int,
    val totalTimeMillis: Long,
    val taktTimeMillis: Long
)
