package com.anucodes.anublogs.models

data class BlogDto(
    val title: String,
    val content: String,
    val category: String,
    val tags: List<String>
)
