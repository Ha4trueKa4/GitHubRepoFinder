package com.example.githubrepofinder.ui

data class Repository(
    val description: String,
    val full_name: String,
    val id: Int,
    val language: String,
    val stargazers_count: Int
)