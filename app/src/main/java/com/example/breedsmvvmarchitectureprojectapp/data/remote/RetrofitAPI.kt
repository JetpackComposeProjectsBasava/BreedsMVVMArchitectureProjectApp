package com.example.breedsmvvmarchitectureprojectapp.data.remote

import com.example.breedsmvvmarchitectureprojectapp.data.model.MessageApiJsonData
import retrofit2.Response
import retrofit2.http.GET

interface RetrofitAPI {
    @GET("breeds/list/all")
    suspend fun getBreeds(): Response<MessageApiJsonData?>?
}