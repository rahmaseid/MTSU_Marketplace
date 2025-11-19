package com.example.mtsumarketplace.activities

import com.example.mtsumarketplace.R
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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

