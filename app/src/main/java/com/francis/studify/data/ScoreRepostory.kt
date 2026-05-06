package com.francis.studify.data

import com.google.firebase.firestore.FirebaseFirestore

object ScoreRepository {

    fun addScore(userId: String, termId: String, score: Double) {

        val db = FirebaseFirestore.getInstance()

        val data = mapOf(
            "userId" to userId,
            "termId" to termId,
            "score" to score
        )

        db.collection("results")
            .add(data)
    }
}