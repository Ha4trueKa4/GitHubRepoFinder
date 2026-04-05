package com.example.githubrepofinder.ui

data class Repository(
    val description: String? = null,
    val full_name: String,
    val id: Int,
    val language: String? = null,
    val stargazers_count: Int
)
