package com.example.sgtmmyapp

import android.media.metrics.Event
import android.os.Build
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.*
import kotlinx.serialization.*
import kotlinx.serialization.json.*
import java.time.Instant
import java.util.TimeZone


object EventCounter {
    var  bundleSequentialIndex = 11
}

@Serializable
data class EventItem2(
    val name: String,
    val params: Params2
)


@Serializable
data class AppEvent2(
    val events: List<EventItem2> = emptyList(),
    val user_properties: Map<String, String> = emptyMap(),
//    val client_id: String,
    val app_id: String,
    @SerialName("x-ga-app_instance_id")
    val app_instance_id: String,
    @SerialName("x-ga-timestamp_millis")
    val timestamp: Long,
    val firebase_id: String,
    val event_origin: String,
    @SerialName("x-ga-gmp_app_id")
    val gmp_app_id: String,
    @SerialName("x-ga-resettable_device_id")
    val resettable_device_id: String,
    val manual_tracking: Int,
    val realtime: Int,
    @SerialName("x-ga-bundle_sequential_index")
    val bundle_sequential_index: Int,
    @SerialName("x-ga-device_model")
    val device_model: String,
    @SerialName("x-ga-dma")
    val dma: Boolean,
    @SerialName("x-ga-gcs")
    val gcs: String,
    @SerialName("x-ga-limited_ad_tracking")
    val limited_ad_tracking: Boolean,
    @SerialName("x-ga-time_zone_offset_minutes")
    val time_zone_offset_minutes: Int,
    @SerialName("x-ga-system_properties")
    val system_properties: SystemProperties,
    @SerialName("x-ga-platform")
    val platform: String
)

@Serializable
data class SystemProperties(
    val service_upload: Boolean,
    val start_timestamp_millis: Long,
    val upload_timestamp_millis: Long
)

@Serializable
data class Params2(
    val screen: String,
    val screen_class: String,
)

suspend fun sendEventToSGTM2() {
    val sgtmEndpoint = "https://dora.ishiyaki-imo.com/front?type=direct"  // ← sGTM側の公開エンドポイント
    val event = AppEvent2(
        app_instance_id = "17357b25b757907f6b1417aea1aaef20",
        events = listOf(
            EventItem2(
                name = "login",
                params = Params2(
                    screen = "Direct TOP",
                    screen_class = "Direct TOP Class"
                )
            )
        ),
        user_properties = mapOf("login_id" to "WEB111"),
        app_id = "com.example.sgtmmyapp",
        firebase_id = "eem8XxB8TT2Ullf1IAxvZ3",
        platform = "android",
        timestamp = System.currentTimeMillis(),
        event_origin = "app",
        gmp_app_id = "1:1098593147310:android:f9d452092b3f38c7c9903f",
        resettable_device_id = "a6495a8c-acf0-436c-b06d-6e946c71736a",
        manual_tracking = 1,
        realtime = 1,
        bundle_sequential_index = EventCounter.bundleSequentialIndex++,
        device_model = Build.MODEL,
        dma = false,
        gcs = "G1--",
        limited_ad_tracking = false,
        time_zone_offset_minutes = TimeZone.getDefault().rawOffset / 60000,
        system_properties = SystemProperties(
            service_upload = true,
            start_timestamp_millis = System.currentTimeMillis(),
            upload_timestamp_millis = System.currentTimeMillis()
        )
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
