package com.example.mtsumarketplace.ui.elements

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mtsumarketplace.network.SupabaseApi
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.*
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Columns.Companion.raw
import kotlinx.coroutines.launch
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json


@Composable
fun FavoritesPage(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var favorites: List<Listing>? by remember { mutableStateOf(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            val user = SupabaseApi.client.auth.currentUserOrNull()
            if (user == null) {
                Toast.makeText(context, "You must be logged in to see favorites", Toast.LENGTH_SHORT).show()
                loading = false
                favorites = emptyList()
                return@launch
            }

            try {
                favorites = fetchFavoriteListings()
            } catch (e: Exception) {
                Log.e("FavoritesPage", "Error fetching favorites", e)
                Toast.makeText(context, "Failed to load favorites", Toast.LENGTH_SHORT).show()
                favorites = emptyList()
            } finally {
                loading = false
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        when {
            loading -> {
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            favorites.isNullOrEmpty() -> {
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    Text("No favorites yet!")
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(favorites!!) { listing ->
                        FavoriteListingCard(listing)
                    }
                }
            }
        }
    }
}
@Composable
fun FavoriteListingCard(listing: Listing) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Show image if the listing has one
            listing.image?.let { imageUrl ->
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = listing.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Title
            Text(
                text = listing.name,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))

            // Description
            Text(
                text = listing.description,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Price
            Text(
                text = "$${listing.price}",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}


@kotlinx.serialization.Serializable
data class FavoriteRow(
    val listing_id: Int,
    val user_id: String? = null
)

suspend fun fetchFavoriteListings(): List<Listing> {
    return try {
        val user = SupabaseApi.client.auth.currentUserOrNull()
            ?: return emptyList()

        val favorites = SupabaseApi.client
            .from("favorites")
            .select(columns = Columns.list("listing_id", "user_id")) // <-- include user_id
            .decodeList<FavoriteRow>()
            .filter { it.user_id == user.id }


        val favoriteIds = favorites.map { it.listing_id }

        if (favoriteIds.isEmpty()) return emptyList()

        // Build IN list: (1,2,3)
        val inList = favoriteIds.joinToString(",", "(", ")")

        // Final filter string
        val filterString = "id=in.$inList"

        Log.d("SupabaseFetch", "Filter string = $filterString")

        // Fetch full listings
        val listings = SupabaseApi.client
            .from("listings")
            .select()
            .decodeList<Listing>()

        listings.filter { it.id in favoriteIds }

    } catch (e: Exception) {
        Log.e("SupabaseFetch", "Error fetching favorite listings", e)
        emptyList()
    }
}


