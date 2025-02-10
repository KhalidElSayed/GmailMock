package com.kelsayed.data.remote.api

import com.kelsayed.data.dto.emaildetails.EmailDetailsDto
import com.kelsayed.data.dto.emaillist.EmailListItemDto
import com.kelsayed.domain.model.emaildetails.EmailDetailsModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("api/v1/emaillist")
    suspend fun getEmailList(): Response<ArrayList<EmailListItemDto>>

    @GET("api/v1/emaildetails")
    suspend fun getEmailDetails(): Response<ArrayList<EmailDetailsDto>>
}