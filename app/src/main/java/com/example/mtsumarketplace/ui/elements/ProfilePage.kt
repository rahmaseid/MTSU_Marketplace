package com.example.mtsumarketplace.ui.elements

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mtsumarketplace.network.SupabaseApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch

@Composable
fun ProfilePage(
    modifier: Modifier = Modifier,
    onSignOut: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()

    // State to hold email
    var email by remember { mutableStateOf("Loading...") }

    // Collect the current session once
    LaunchedEffect(Unit) {
        val session = SupabaseApi.client.auth.currentSessionOrNull()
        email = session?.user?.email ?: "Unknown"
    }

    // Sample favorites list (replace with your real data)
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

        // Sign out button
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

