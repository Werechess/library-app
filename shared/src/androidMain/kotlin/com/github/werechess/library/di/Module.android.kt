package com.github.werechess.library.di

import com.github.werechess.library.features.common.data.database.DatabaseFactory
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module
    get() = module {
        single<HttpClientEngine> { CIO.create() }
        single { DatabaseFactory(androidApplication()) }
    }
