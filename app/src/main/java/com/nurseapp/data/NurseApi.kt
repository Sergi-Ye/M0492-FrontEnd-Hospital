package com.nurseapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface NurseApi {

    @GET("nurse/index")
    suspend fun getNurses(): List<Nurse>
}

object ApiClient {

    private const val BASE_URL = "http://localhost:8080/"

    val nurseApi: NurseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NurseApi::class.java)
    }
}