package com.jirigongol.meteora.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun createHttpClient(): HttpClient {
    return HttpClient {
        expectSuccess = true

        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                }
            )
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    val sanitizedMessage = message.replace(
                        Regex("(?i)(appid=)[^&\\s]+"),
                        "$1***"
                    )

                    println("Ktor: $sanitizedMessage")
                }
            }

            level = LogLevel.ALL
        }
    }
}
