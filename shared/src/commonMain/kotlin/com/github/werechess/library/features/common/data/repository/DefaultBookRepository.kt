package com.github.werechess.library.features.common.data.repository

import androidx.sqlite.SQLiteException
import co.touchlab.kermit.Logger
import com.github.werechess.library.core.domain.DataError
import com.github.werechess.library.core.domain.EmptyResult
import com.github.werechess.library.core.domain.Result
import com.github.werechess.library.core.domain.map
import com.github.werechess.library.features.common.data.database.FavoriteBookDao
import com.github.werechess.library.features.common.data.mapper.toBook
import com.github.werechess.library.features.common.data.mapper.toBookEntity
import com.github.werechess.library.features.common.data.network.RemoteBookDataSource
import com.github.werechess.library.features.common.domain.Book
import com.github.werechess.library.features.common.domain.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultBookRepository(
    private val remoteBookDataSource: RemoteBookDataSource,
    private val favoriteBookDao: FavoriteBookDao,
) : BookRepository {

    override suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(query)
            .map { dto ->
                dto.results.map { it.toBook() }
            }
    }

    override suspend fun getBookDescription(bookId: String): Result<String?, DataError> {
        val localResult = favoriteBookDao.getFavoriteBook(bookId)

        return if (localResult == null) {
            remoteBookDataSource
                .getBookDetails(bookId)
                .map { it.description }
        } else {
            Result.Success(localResult.description)
        }
    }

    override fun getFavoriteBooks(): Flow<List<Book>> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { bookEntities ->
                bookEntities.map { it.toBook() }
            }
    }

    override fun isBookFavorite(id: String): Flow<Boolean> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { bookEntities ->
                bookEntities.any { it.id == id }
            }
    }

    override suspend fun addToFavorites(book: Book): EmptyResult<DataError.Local> {
        return try {
            favoriteBookDao.upsert(book.toBookEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Logger.e(e) { "DBG: Logger -> $e" }
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun removeFromFavorites(id: String) {
        favoriteBookDao.deleteFavoriteBook(id)
    }
}
