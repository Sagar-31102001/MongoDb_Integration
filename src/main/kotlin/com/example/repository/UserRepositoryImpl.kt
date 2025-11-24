package com.example.repository

import com.example.database.DatabaseFactory
import com.example.models.User
import org.litote.kmongo.eq

class UserRepositoryImpl : UserRepository {

    private val users= DatabaseFactory.database.getCollection<User>();

    override suspend fun addUser(user: User): Boolean {
       return users.insertOne(user).wasAcknowledged();
    }

    override suspend fun getUsers(): List<User> {
        return users.find().toList();
    }

    override suspend fun getUserById(id: String): User? {
        return  users.findOne(User::id eq id);
    }

    override suspend fun updateUser(id: String, user: User): Boolean {
       return users.replaceOne(User::id eq id,user).wasAcknowledged();
    }

    override suspend fun deleteUser(id: String): Boolean {
        return  users.deleteOne(User::id eq id).wasAcknowledged();
    }

}