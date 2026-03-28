package com.github.werechess.library.features.common.domain

import com.github.werechess.library.core.domain.DataError
import com.github.werechess.library.core.domain.EmptyResult
import com.github.werechess.library.core.domain.Result
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote>
    suspend fun getBookDescription(bookId: String): Result<String?, DataError>

    fun getFavoriteBooks(): Flow<List<Book>>
    fun isBookFavorite(id: String): Flow<Boolean>
    suspend fun addToFavorites(book: Book): EmptyResult<DataError.Local>
    suspend fun removeFromFavorites(id: String)
}
