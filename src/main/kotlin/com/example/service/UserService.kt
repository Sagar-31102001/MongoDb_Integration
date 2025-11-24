package com.example.service

import com.example.models.User
import com.example.repository.UserRepository

class UserService(private val userRepo: UserRepository) {

    suspend fun createUser(user: User): Boolean{
        return userRepo.addUser(user);
    }

    suspend fun getAllUsers(): List<User>{
        return userRepo.getUsers();
    }

    suspend fun getUserById(id:String):User?{
        return userRepo.getUserById(id);
    }

    suspend fun updateUser(id: String,user: User): Boolean{
        return userRepo.updateUser(id,user);
    }

    suspend fun removeUser(id: String): Boolean{
        return userRepo.deleteUser(id);
    }
}