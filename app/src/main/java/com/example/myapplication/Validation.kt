package com.example.myapplication  // Make sure this matches your package name

object Validation {

    fun isEmpty(input: String): Boolean {
        return input.trim().isEmpty()
    }

    fun areCredentialsValid(username: String, password: String): Boolean {
        return username == "admin" && password == "password123"
    }
}