package com.github.werechess.library.features.common.data.mapper

import com.github.werechess.library.features.common.data.database.BookEntity
import com.github.werechess.library.features.common.data.dto.SearchedBookDto
import com.github.werechess.library.features.common.domain.Book

fun SearchedBookDto.toBook(): Book {
    return Book(
        id = id.substringAfterLast("/"),
        title = title,
        imageUrl = if (coverKey != null) {
            "https://covers.openlibrary.org/b/olid/${coverKey}-L.jpg"
        } else {
            "https://covers.openlibrary.org/b/id/${coverAlternativeKey}-L.jpg"
        },
        authors = authorNames ?: emptyList(),
        description = null,
        languages = languages ?: emptyList(),
        ratingsAverage = ratingsAverage,
        numPagesMedian = numPagesMedian,
    )
}

fun Book.toBookEntity(): BookEntity {
    return BookEntity(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        languages = languages,
        authors = authors,
        ratingsAverage = ratingsAverage,
        numPagesMedian = numPagesMedian,
    )
}

fun BookEntity.toBook(): Book {
    return Book(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        languages = languages,
        authors = authors,
        ratingsAverage = ratingsAverage,
        numPagesMedian = numPagesMedian,
    )
}
