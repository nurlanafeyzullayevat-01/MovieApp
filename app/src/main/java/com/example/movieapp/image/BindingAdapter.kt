package com.example.movieapp.image

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.example.movieapp.util.ImageEnum


@BindingAdapter("load_top")
fun loadTop(imageView: ImageView, url: String?) {
    if (!url.isNullOrEmpty()) {
        imageView.loadImage(url, ImageEnum.MOVIE_IMAGE)
    }
}

@BindingAdapter("load_now")
fun loadNow(imageView: ImageView, url: String?) {
    if (!url.isNullOrEmpty()) {
        imageView.loadImage(url, ImageEnum.NOW_PLAYING_IMAGE)
    }
}

@BindingAdapter("load_pop")
fun loadPop(imageView: ImageView, url: String?) {
    if (!url.isNullOrEmpty()) {
        imageView.loadImage(url, ImageEnum.POPULARITY_IMAGE)
    }
}

@BindingAdapter("load_up")
fun loadUp(imageView: ImageView, url: String?) {
    if (!url.isNullOrEmpty()) {
        imageView.loadImage(url, ImageEnum.UPCOMING_IMAGE)
    }
}

@BindingAdapter("load_sr")
fun loadSr(imageView: ImageView, url: String?) {
    if (!url.isNullOrEmpty()) {
        imageView.loadImage(url, ImageEnum.UPCOMING_IMAGE)
    }
}

