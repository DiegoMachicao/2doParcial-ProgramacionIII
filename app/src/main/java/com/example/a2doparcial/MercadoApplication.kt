package com.example.a2doparcial

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory

class MercadoApplication : Application(), ImageLoaderFactory {
    override fun newImageLoader(): ImageLoader =
        ImageLoader.Builder(this)
            .respectCacheHeaders(false)
            .build()
}
