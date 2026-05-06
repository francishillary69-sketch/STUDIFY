package com.francis.studify.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.francis.studify.components.LeaderboardRow
import com.francis.studify.data.RankingRepository
import com.francis.studify.data.ResultItem

@Composable
fun RankingsScreen() {

    val repo = remember { RankingRepository() }
    var results by remember { mutableStateOf(listOf<ResultItem>()) }

    LaunchedEffect(Unit) {
        repo.getLeaderboard("2026_T1") {
            results = it
        }
    }

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(results) { item ->
            LeaderboardRow(item)
        }
    }
}
