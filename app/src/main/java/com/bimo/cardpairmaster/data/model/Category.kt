package com.bimo.cardpairmaster.data.model

data class Category(
    val id: String = System.currentTimeMillis().toString(),
    val imageUrl: String,
    val bgUrl: String? = null,
    val label: String,
    val titles: List<String>,
)