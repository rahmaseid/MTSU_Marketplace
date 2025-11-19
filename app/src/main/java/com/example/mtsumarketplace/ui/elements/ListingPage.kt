package com.example.mtsumarketplace.ui.elements


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.unit.dp
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.Dispatchers

import kotlinx.coroutines.withContext
import android.util.Log
import kotlinx.serialization.Serializable
@Serializable
data class Listing(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val image: String? = null
)


val supabase = createSupabaseClient(
    supabaseUrl = "https://hjtgpmbpjqysqlqoemir.supabase.co",
    supabaseKey = "sb_publishable_YcG-Yc2upBa5spydMB61Sw_Oi1OLVJU"
) {
    install(Postgrest)
}

suspend fun fetchListings(): List<Listing> {
    return try {
        supabase.from("listings").select().decodeList<Listing>()
    } catch (e: Exception) {
        Log.e("SupabaseFetch", "Error fetching listings", e)
        emptyList()
    }
}

@Composable
fun ListingPage(modifier: Modifier = Modifier) {
    val listingsState = produceState<List<Listing>?>(initialValue = null) {
        value = fetchListings()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val listings = listingsState.value

        if (listings == null) {
            // Loading
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(listings) { listing ->
                    ListingCard(listing)
                }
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

            // Show image if available
            listing.image?.let { imageUrl ->
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = listing.name ?: "Listing image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = listing.name ?: "Unnamed Item",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = listing.description ?: "No description",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = listing.price?.let { "$$it" } ?: "No price",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
