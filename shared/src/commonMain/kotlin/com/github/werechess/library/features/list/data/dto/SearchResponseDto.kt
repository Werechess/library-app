package com.github.werechess.library.features.list.data.dto

import com.github.werechess.library.features.common.data.dto.SearchedBookDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDto(
    @SerialName("docs") val results: List<SearchedBookDto>,
)
