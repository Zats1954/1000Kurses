package ru.zatsoft.b1000kurses.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import retrofit2.http.*
import ru.zatsoft.b1000kurses.BuildConfig
import ru.zatsoft.b1000kurses.dto.Courses

import java.util.concurrent.TimeUnit


private val logging = HttpLoggingInterceptor().apply {
    if (BuildConfig.DEBUG) {
        level = HttpLoggingInterceptor.Level.BODY
    }
}

private var okhttp = OkHttpClient.Builder()
    .addInterceptor(logging)
    .addInterceptor{chain ->
            val newRequest = chain.request()
                .newBuilder()
                .build()
            return@addInterceptor chain.proceed(newRequest)
        }
    .connectTimeout(30, TimeUnit.SECONDS)
    .build()

private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BuildConfig.BASE_URL)
    .client(okhttp)
    .build()

interface CoursesApiService {

    @GET("u/0/uc")
    suspend fun getAll(@Query("id") id: String = "15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q")
            :Response<Courses>
}

object CoursesApi {
    val service: CoursesApiService by lazy( retrofit::create )
}
