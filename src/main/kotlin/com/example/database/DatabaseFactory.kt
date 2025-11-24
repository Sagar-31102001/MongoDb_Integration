package com.example.database

import com.typesafe.config.ConfigFactory
import org.litote.kmongo.coroutine.coroutine
import org.litote.kmongo.reactivestreams.KMongo
import org.litote.kmongo.coroutine.CoroutineClient
import org.litote.kmongo.coroutine.CoroutineDatabase

object DatabaseFactory {

    private val config = ConfigFactory.load()

    private val mongoUrl = config.getString("ktor.mongodb.url")
    private val databaseName = config.getString("ktor.mongodb.database")

    private val client: CoroutineClient = KMongo.createClient(mongoUrl).coroutine
    val database: CoroutineDatabase = client.getDatabase(databaseName)
}
