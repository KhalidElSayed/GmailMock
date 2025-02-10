package com.kelsayed.domain.usecase

import com.kelsayed.domain.repository.EmailRepository
import javax.inject.Inject

class EmailListUsecase @Inject constructor(private val repository: EmailRepository) {
    suspend operator fun invoke() = repository.getEmailList()
}