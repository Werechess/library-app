package com.github.werechess.library.features.common.data.network

import com.github.werechess.library.core.domain.DataError
import com.github.werechess.library.core.domain.Result
import com.github.werechess.library.features.detail.data.dto.BookWorkDto
import com.github.werechess.library.features.list.data.dto.SearchResponseDto

interface RemoteBookDataSource {

    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null,
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}
