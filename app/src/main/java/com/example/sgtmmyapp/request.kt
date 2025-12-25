package com.example.sgtmmyapp

import android.media.metrics.Event
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.*
import kotlinx.serialization.*
import kotlinx.serialization.json.*
import java.time.Instant

@Serializable
data class EventItem(
    val name: String,
    val params: Params
)

@Serializable
data class Item(
    val item_id: String,
    val item_name: String,
    val price: Int
)

@Serializable
data class AppEvent(
    val events: List<EventItem> = emptyList(),
    val user_properties: Map<String, String> = emptyMap(),
//    val client_id: String,
    val app_instance_id: String
)

@Serializable
data class Params(
    val currency: String,
    val value: Double,
    val transaction_id: String,
    val screen: String,
    val screen_class: String,
    val items: List<Item> = emptyList(),
    val user_data: Map<String, String> = emptyMap()
)

suspend fun sendEventToSGTM() {
    val sgtmEndpoint = "https://dora.ishiyaki-imo.com/app?type=direct"  // ← sGTM側の公開エンドポイント
    val event = AppEvent(
//        client_id = "abc123",
        app_instance_id = "com.example.sgtmmyapp",
        events = listOf(
            EventItem(
                name = "screen_name",
                params = Params(
                    currency = "JPY",
                    value = 1500.0,
                    transaction_id = "ABC123",
                    screen = "Direct TOP",
                    screen_class = "Direct TOP Class",
                    items = listOf(
                        Item(
                            item_id = "s-11",
                            item_name = "shirt11",
                            price = 1050
                        ),
                        Item(
                            item_id = "t-22",
                            item_name = "T-shirt22",
                            price = 750
                        ),
                        ),
                    user_data = mapOf("email" to "abc@gmail.com")
                )
            )
        ),
        user_properties = mapOf("login_id" to "WEB111")
    )

    val client = HttpClient(CIO)
    try {
        val response = client.post(sgtmEndpoint) {
            contentType(ContentType.Application.Json)
            headers { append("x-gtm-server-preview", "ZW52LTN8bmRNOWV4bzB4VTNZaHhrc3RZOU0xQXwxOWIwMWZjYmE4Zjk4YTc3YWUxM2U=") }
            setBody(Json.encodeToString(event))
        }
        println("sGTM Response: ${response.status}")
    } finally {
        client.close()
    }
}
