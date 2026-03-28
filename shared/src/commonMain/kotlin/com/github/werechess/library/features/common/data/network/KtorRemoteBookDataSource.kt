package com.github.werechess.library.features.common.data.network

import com.github.werechess.library.core.data.network.safeCall
import com.github.werechess.library.core.domain.DataError
import com.github.werechess.library.core.domain.Result
import com.github.werechess.library.features.detail.data.dto.BookWorkDto
import com.github.werechess.library.features.list.data.dto.SearchResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

private const val BASE_URL = "https://openlibrary.org"

class KtorRemoteBookDataSource(
    private val httpClient: HttpClient,
) : RemoteBookDataSource {

    override suspend fun searchBooks(
        query: String,
        resultLimit: Int?,
    ): Result<SearchResponseDto, DataError.Remote> {
        return safeCall<SearchResponseDto> {
            httpClient.get(
                urlString = "$BASE_URL/search.json"
            ) {
                parameter("q", query)
                parameter("limit", resultLimit)
                parameter("language", "eng")
                parameter(
                    "fields", "key," +
                            "title," +
                            "language," +
                            "author_name," +
                            "cover_edition_key," +
                            "cover_i," +
                            "ratings_average," +
                            "number_of_pages_median"
                )
            }
        }
    }

    override suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote> {
        return safeCall<BookWorkDto> {
            httpClient.get(
                urlString = "$BASE_URL/works/$bookWorkId.json"
            )
        }
    }
}
