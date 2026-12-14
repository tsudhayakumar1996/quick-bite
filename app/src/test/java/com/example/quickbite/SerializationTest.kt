package com.example.quickbite

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Test

@Serializable
data class User(val name: String, val age: Int)

class SerializationTest {
    @Test
    fun tryIt() {
        val user = User("Uday", 30)

        val text = Json.encodeToString(user)
        println(text)

        val back = Json.decodeFromString<User>(text)
        println(back)
    }
}