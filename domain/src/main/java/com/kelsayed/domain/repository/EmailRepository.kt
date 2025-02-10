package com.kelsayed.domain.repository

import com.kelsayed.core.error.Failure
import com.kelsayed.core.functional.Either
import com.kelsayed.domain.model.emaildetails.EmailDetailsModel
import com.kelsayed.domain.model.emaillist.EmailListItemModel

interface EmailRepository {
    suspend fun getEmailList(): Either<Failure, List<EmailListItemModel>>
    suspend fun getEmailDetails(): Either<Failure, EmailDetailsModel>
}