package com.github.werechess.library.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.github.werechess.library.core.data.network.createHttpClient
import com.github.werechess.library.features.common.data.database.DatabaseFactory
import com.github.werechess.library.features.common.data.database.FavoriteBookDatabase
import com.github.werechess.library.features.common.data.network.KtorRemoteBookDataSource
import com.github.werechess.library.features.common.data.network.RemoteBookDataSource
import com.github.werechess.library.features.common.data.repository.DefaultBookRepository
import com.github.werechess.library.features.common.domain.BookRepository
import com.github.werechess.library.features.common.presentation.SelectedBookViewModel
import com.github.werechess.library.features.detail.presentation.BookDetailViewModel
import com.github.werechess.library.features.list.presentation.BookListViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.create

expect val platformModule: Module

val sharedModule = module {
    single { create(::createHttpClient) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::DefaultBookRepository).bind<BookRepository>()

    single<FavoriteBookDatabase> {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
    single { get<FavoriteBookDatabase>().favoriteBookDao }

    viewModelOf(::BookListViewModel)
    viewModelOf(::BookDetailViewModel)
    viewModelOf(::SelectedBookViewModel)
}
