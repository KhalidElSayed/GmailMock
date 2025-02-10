package com.kelsayed.data.dto.emaildetails


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Payload(
    @SerialName("from")
    val senderInfo: SenderInfo,
    @SerialName("to")
    val to: List<RecipientInfo>?,
    @SerialName("cc")
    val cc: List<RecipientInfo>?,
    @SerialName("bcc")
    val bcc: List<RecipientInfo>?,
    @SerialName("subject")
    val subject: String?,
    @SerialName("date")
    val date: String?,
    @SerialName("attachments")
    val attachments: List<Attachment?>?
)