package com.github.werechess.library.features.detail.presentation

import com.github.werechess.library.features.common.domain.Book

data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null,
)
