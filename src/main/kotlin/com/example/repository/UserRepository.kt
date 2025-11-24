package com.example.repository

import com.example.models.User

interface UserRepository{
    suspend fun addUser(user: User): Boolean
    suspend fun getUsers(): List<User>

    suspend fun getUserById(id:String):User?;

    suspend fun updateUser(id: String, user: User): Boolean

    suspend fun deleteUser(id: String): Boolean
}