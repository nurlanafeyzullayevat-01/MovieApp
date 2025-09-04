package com.example.movieapp.image

import android.view.View
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.Priority
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.example.movieapp.R
import com.example.movieapp.util.Constants.BASE_URL_IMAGE
import com.example.movieapp.util.ImageEnum


fun ImageView.loadImage(url: String, imageEnum: ImageEnum) {
    val options = RequestOptions().centerCrop().placeholder(R.drawable.gray_placeholder)
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .priority(Priority.HIGH).dontAnimate().dontTransform()


    val imageUrl = BASE_URL_IMAGE + url

    Glide.with(this).load(imageUrl).apply(options).into(this)

}
fun View.visible() {
    this.visibility = View.VISIBLE
}

fun View.gone() {
    this.visibility = View.GONE
}