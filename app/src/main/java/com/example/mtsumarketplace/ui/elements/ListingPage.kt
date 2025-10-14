package com.example.mtsumarketplace.ui.elements


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.util.Log
import kotlinx.serialization.Serializable
@Serializable
data class Listing(
    val id: Int,
    val Name: String,
    val Description: String,
    val Price: Double,
    val Image: String? = null
)

val supabase = createSupabaseClient(
    supabaseUrl = "https://hjtgpmbpjqysqlqoemir.supabase.co",
    supabaseKey = "sb_publishable_YcG-Yc2upBa5spydMB61Sw_Oi1OLVJU"
) {
    install(Postgrest)
}

@Composable
fun ListingPage(modifier: Modifier = Modifier) {
    val listingsState = produceState<List<Listing>?>(initialValue = null) {
        value = try {
            withContext(Dispatchers.IO) {
                val result = supabase.from("listings").select().decodeList<Listing>()
                Log.d("SupabaseFetch", "Fetched listings: $result")
                result
            }
        } catch (e: Exception) {
            Log.e("SupabaseFetch", "Error fetching listings", e)
            emptyList()
        }

    }

    Box(modifier = Modifier.fillMaxSize()) {
        listingsState.value?.let { listings ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(listings) { listing ->
                    ListingCard(listing)
                }
            }
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun ListingCard(listing: Listing) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = listing.Name, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = listing.Description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "$${listing.Price}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
