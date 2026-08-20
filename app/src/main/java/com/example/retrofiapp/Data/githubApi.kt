package com.example.retrofiapp.Data

import com.example.retrofiapp.Model.GitRepo
import com.example.retrofiapp.Model.GitResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


private const val BASE_URL = "https://api.github.com/"

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .build()


interface GithubApiService{
    @GET("search/repositories")
    suspend fun getrepo(
        @Query("q") query: String
    ): GitResponse

}

object GitApi{
    val retrofitService: GithubApiService by lazy{
        retrofit.create(GithubApiService::class.java)
    }
}