package com.mavericks_sign_up_screen.recyclerview

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiInterface {
    @GET("/posts")
    fun getPosts(): Call<List<Post>>

    @GET("/posts/{postId}")
    fun getPostById(@Path("postId") postId: Int): Call<Post>

    @GET("/comments")
    fun getCommentsByPostId(@Query("postId") postId: Int): Call<List<Comment>>
}

