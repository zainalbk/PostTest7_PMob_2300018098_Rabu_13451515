package com.zainal.posttest7_pmob_2300018098_rabu_13451515

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("en/books")
    fun getBooks(): Call<List<Book>>
}
