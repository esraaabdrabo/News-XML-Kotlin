package com.sr.news.api

import com.sr.news.api.models.Sources
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsServices {

    @GET("v2/top-headlines/sources")
    fun getSources(
        @Query("ApiKey") key: String = ""
    ): Call<Sources>
}