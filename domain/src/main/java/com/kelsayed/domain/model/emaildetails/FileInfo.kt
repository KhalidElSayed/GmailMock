package com.kelsayed.domain.model.emaildetails

data class FileInfo(
    val filename: String,
    val mimeType: String,
    val size: Long = 0L,
    val downloadUrl: String? = null
)
