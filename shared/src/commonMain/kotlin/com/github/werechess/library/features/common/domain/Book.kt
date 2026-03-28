package com.github.werechess.library.features.common.domain

data class Book(
    val id: String,
    val title: String,
    val description: String?,
    val imageUrl: String,
    val authors: List<String>,
    val languages: List<String>,
    val ratingsAverage: Double?,
    val numPagesMedian: Int?,
)
