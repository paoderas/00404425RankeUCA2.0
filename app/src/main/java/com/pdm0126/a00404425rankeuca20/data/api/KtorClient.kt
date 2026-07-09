package com.pdm0126.a00404425rankeuca20.data.api

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {

    private const val BASE_URL = "https://qjcxdvfzyseuvezacxsd.supabase.co/functions/v1/rankeuca/"


    var apiKey: String? = null

    val client = HttpClient(OkHttp) {


        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            })
        }


        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    Log.d("KtorClient", message)
                }
            }
            level = LogLevel.ALL
        }


        defaultRequest {
            url(BASE_URL)
            header(HttpHeaders.ContentType, "application/json")
            header(HttpHeaders.Accept, "application/json")


            val tokenAsignado = apiKey ?: "343afa4a-71cb-4df6-91e3-26db209cf925"
            header(HttpHeaders.Authorization, "Bearer $tokenAsignado")
        }
    }
}