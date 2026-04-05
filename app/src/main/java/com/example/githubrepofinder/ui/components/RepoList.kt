package com.example.githubrepofinder.ui.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.githubrepofinder.ui.Repository

@Composable
fun RepoList(modifier: Modifier = Modifier, repos : List<Repository>) {
    LazyColumn {
        items(repos) {
            item ->
            RepoCard(repo = item)
        }
    }
}