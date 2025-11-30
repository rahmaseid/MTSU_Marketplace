package com.example.mtsumarketplace.ui.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mtsumarketplace.network.SupabaseApi
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch

@Composable
fun ProfilePage(
    modifier: Modifier = Modifier,
    onSignOut: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()


    var email by remember { mutableStateOf("Loading...") }


    LaunchedEffect(Unit) {
        val session = SupabaseApi.client.auth.currentSessionOrNull()
        email = session?.user?.email ?: "Unknown"
    }


    var favorites by remember { mutableStateOf(listOf("Favorite 1", "Favorite 2", "Favorite 3")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // User email
        Text(text = "Email: $email")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            coroutineScope.launch {
                SupabaseApi.client.auth.signOut()
                onSignOut()
            }
        }) {
            Text("Sign Out")
        }

        Spacer(modifier = Modifier.height(32.dp))



    }
}

