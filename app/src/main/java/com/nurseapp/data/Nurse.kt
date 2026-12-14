package com.nurseapp.data

data class Nurse(
    val idNurse: Int? = null,
    val username: String,
    val password: String? = null,
    val name: String,
    val surname: String,
    val email: String
)
