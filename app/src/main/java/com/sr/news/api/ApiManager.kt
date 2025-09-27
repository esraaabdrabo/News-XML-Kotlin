package com.sr.news.api


import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiManager {
    companion object {
        private var retroFit: Retrofit? = null


        private fun initRetroFit(): Retrofit {
            if (retroFit == null) {
                val loggingInterceptor =
                    HttpLoggingInterceptor { message: String -> Log.e("okhttp", message) }


//            val loggingInterceptor = object:HttpLoggingInterceptor.Logger{
//                override fun log(message: String) {
//                    Log.e( "okhttp", message)
//                }
//
//            }
                val httpClient =
                    OkHttpClient.Builder().addInterceptor(
                        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
                    ).build()

                retroFit = Retrofit.Builder().client(httpClient).baseUrl("https://newsapi.org/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
            }

            return retroFit!!
        }

        fun getNewsServices(): NewsServices {
            return initRetroFit().create(NewsServices::class.java)
        }
    }
}