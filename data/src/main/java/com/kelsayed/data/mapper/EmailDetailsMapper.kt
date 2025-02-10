package com.kelsayed.data.mapper

import com.kelsayed.core.functional.mapOrDefault
import com.kelsayed.core.functional.orDefault
import com.kelsayed.core.mapper.ResultMapper
import com.kelsayed.data.dto.emaildetails.EmailDetailsDto
import com.kelsayed.data.dto.emaildetails.RecipientInfo
import com.kelsayed.data.dto.emaildetails.SenderInfo
import com.kelsayed.domain.model.emaildetails.EmailDetailsModel
import com.kelsayed.domain.model.emaildetails.FileInfo
import com.kelsayed.domain.model.emaildetails.RecipientModel
import com.kelsayed.domain.model.emaildetails.SenderInfoModel
import javax.inject.Inject

class EmailDetailsMapper @Inject constructor() : ResultMapper<List<EmailDetailsDto>, EmailDetailsModel> {
    override fun map(input: List<EmailDetailsDto>): EmailDetailsModel = input.first().toModel()
}

private fun EmailDetailsDto.toModel(): EmailDetailsModel {
    return EmailDetailsModel(
        id = id!!,
        from = payload.senderInfo.toSenderInfoModel(),
        to = payload.to.toRecipientModel(),
        cc = payload.cc.toRecipientModel(),
        bcc = payload.bcc.toRecipientModel(),
        subject = payload.subject.orEmpty(),
        htmlBody = body?.html,
        plainBody = body?.text.orEmpty(),
        date = payload.date.orEmpty(),
        isImportant = isImportant.orDefault(),
        isStarred = labels.contains("Starred"),
        isPromotional = isPromotional.orDefault(),
        fileInfo = payload.attachments.mapOrDefault(emptyList()) {
            FileInfo(
                filename = it?.filename.orEmpty(),
                mimeType = it?.mimeType.orEmpty(),
                size = it?.size ?: 0L,
                downloadUrl = it?.downloadUrl
            )
        },
        labels = labels.mapOrDefault {
            it.orEmpty()
        }
    )
}

private fun SenderInfo.toSenderInfoModel() = SenderInfoModel(email, name, profileImage)

private fun List<RecipientInfo>?.toRecipientModel() =
    this.mapOrDefault { RecipientModel(it.email, it.name) }