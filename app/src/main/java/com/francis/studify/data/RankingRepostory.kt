package com.francis.studify.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class RankingRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getLeaderboard(termId: String, onResult: (List<ResultItem>) -> Unit) {

        db.collection("results")
            .whereEqualTo("termId", termId)
            .orderBy("score", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { snapshot ->

                val list = snapshot.toObjects(ResultItem::class.java).toMutableList()

                var rank = 1
                var lastScore: Double? = null

                list.forEachIndexed { index, item ->
                    if (lastScore == null || item.score < lastScore!!) {
                        rank = index + 1
                    }
                    item.rank = rank
                    lastScore = item.score
                }

                onResult(list)
            }
    }
}
