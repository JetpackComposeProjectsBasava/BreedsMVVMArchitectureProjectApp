package com.example.breedsmvvmarchitectureprojectapp.data.repository

import com.example.breedsmvvmarchitectureprojectapp.data.model.MessageApiJsonData
import com.example.breedsmvvmarchitectureprojectapp.data.remote.RetrofitAPI
import com.example.breedsmvvmarchitectureprojectapp.data.remote.RetrofitHelper
import retrofit2.Response
import retrofit2.create

class MessageRepository {
    private val retrofitAPI = RetrofitHelper.getInstance()?.create<RetrofitAPI>()

    suspend fun fetchMessages(): Response<MessageApiJsonData?>? {
        return retrofitAPI?.getBreeds()
    }
}