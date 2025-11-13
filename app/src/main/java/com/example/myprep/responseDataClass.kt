package com.example.myprep

data class responseDataClass(
    val limit: Int,
    val skip: Int,
    val total: Int,
    val users: List<User>
)