package com.kelsayed.data.mapper

import com.kelsayed.core.functional.orDefault
import com.kelsayed.core.mapper.ResultMapper
import com.kelsayed.data.dto.emaillist.EmailListItemDto
import com.kelsayed.domain.model.emaillist.EmailListItemModel
import javax.inject.Inject

class EmailListMapper @Inject constructor() : ResultMapper<List<EmailListItemDto>, List<EmailListItemModel>> {
    override fun map(input: List<EmailListItemDto>): List<EmailListItemModel> = input.filter {
        it.id != null && it.payload.from != null
    }.map {
        it.toModel()
    }
}

private fun EmailListItemDto.toModel() = EmailListItemModel(
    id = id!!,
    from = payload.from!!,
    subject = payload.subject.orEmpty(),
    profileImage = payload.profileImage!!,
    snippet = snippet.orEmpty(),
    date = payload.date.orEmpty(),
    isImportant = isImportant.orDefault(),
    isStarred = isImportant.orDefault(),
    isPromotional = isPromotional.orDefault()
)
