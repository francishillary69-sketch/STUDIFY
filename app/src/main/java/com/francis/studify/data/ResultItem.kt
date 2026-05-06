package com.francis.studify.data

data class ResultItem(
    val userId: String = "",
    val termId: String = "",
    val score: Double = 0.0,
    val admissionNumber: String = "",
    val email: String = "",
    var rank: Int = 0
)