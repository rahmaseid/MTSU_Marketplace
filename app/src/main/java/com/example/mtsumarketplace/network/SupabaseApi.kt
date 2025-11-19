package com.example.mtsumarketplace.network
import com.example.mtsumarketplace.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.request.post
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.client.request.setBody
class SupabaseApi {
    private val httpClient = HttpClient(Android)

    suspend fun insertStudentProfile(firstName: String, lastName: String, email: String) {
        val url = BuildConfig.SUPABASE_URL + "/rest/v1/student_profiles"

        httpClient.post(url) {
            header("apikey", BuildConfig.SUPABASE_ANON_KEY)
            header("Authorization", "Bearer ${BuildConfig.SUPABASE_ANON_KEY}")
            header("Prefer", "return=representation")
            contentType(ContentType.Application.Json)
            setBody(
                mapOf(
                    "first_name" to firstName,
                    "last_name" to lastName,
                    "email" to email
                )
            )
        }
    }


}