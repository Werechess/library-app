package com.github.werechess.library.features.list.presentation

import com.github.werechess.library.core.presentation.UiText
import com.github.werechess.library.features.common.domain.Book

data class BookListState(
    val searchQuery: String = "",
    val searchResults: List<Book> = emptyList(),
    val favoriteBooks: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null,
)
