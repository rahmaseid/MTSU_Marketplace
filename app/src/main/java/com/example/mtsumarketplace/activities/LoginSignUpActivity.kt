package com.example.mtsumarketplace.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mtsumarketplace.R
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest


val supabase = createSupabaseClient(
    supabaseUrl = "https://hjtgpmbpjqysqlqoemir.supabase.co",
    supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImhqdGdwbWJwanF5c3FscW9lbWlyIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTk2MDA4NTAsImV4cCI6MjA3NTE3Njg1MH0.qQ4aGIT4Gbpl8k7YiA57WhUUjWXImOgJcuEKWi_RBSY"
) {
    install(Postgrest)
}

class LoginSignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_signup)
    }
}

