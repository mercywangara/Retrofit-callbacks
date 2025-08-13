package com.mavericks_sign_up_screen.recyclerview

data class Comment(
    val postId: Int,
    val id: Int,
    val name: String,
    val email: String,
    val body: String
)
    