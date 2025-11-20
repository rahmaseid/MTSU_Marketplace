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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.launch
import android.util.Log
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.Serializable
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import coil.compose.rememberAsyncImagePainter
import com.example.mtsumarketplace.network.SupabaseApi
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.*

// Listing data class
@Serializable
data class Listing(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val image: String? = null
)

@Serializable
data class NewListing(
    val name: String,
    val description: String,
    val price: Double,
    val image: String? = null
)

@Serializable
data class Favorite(
    val listing_id: Int,
    val user_id: String
)

// Supabase client
val supabase = createSupabaseClient(
    supabaseUrl = "https://hjtgpmbpjqysqlqoemir.supabase.co",
    supabaseKey = "sb_publishable_YcG-Yc2upBa5spydMB61Sw_Oi1OLVJU"
) {
    install(Postgrest)
}

// Fetch listings from Supabase
suspend fun fetchListings(): List<Listing> {
    return try {
        supabase.from("listings").select().decodeList<Listing>()
    } catch (e: Exception) {
        Log.e("SupabaseFetch", "Error fetching listings", e)
        emptyList()
    }
}

@Composable
fun ListingPage(
    modifier: Modifier = Modifier,
    onAddListingClick: () -> Unit
) {
    val listingsState = produceState<List<Listing>?>(initialValue = null) {
        value = fetchListings()
    }

    Box(modifier = modifier.fillMaxSize()) {
        val listings = listingsState.value

        Column(modifier = Modifier.fillMaxSize()) {
            // Add new listing button
            Button(
                onClick = onAddListingClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Add New Listing")
            }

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
}

@Composable
fun ListingCard(listing: Listing) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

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
                    contentDescription = listing.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(text = listing.name, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = listing.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "$${listing.price}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))

            // Favorites button
            Button(onClick = {
                coroutineScope.launch {
                    try {
                        val currentUser = SupabaseApi.client.auth.currentUserOrNull()
                        if (currentUser != null) {
                            val favorite = Favorite(listing.id, currentUser.id)
                            SupabaseApi.client.from("favorites").insert(favorite)
                            Toast.makeText(context, "Added to favorites!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "You must be logged in to favorite", Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        Toast.makeText(context, "Error adding favorite", Toast.LENGTH_SHORT).show()
                    }
                }
            }) {
                Text("Add to Favorites")
            }
        }
    }
}



@Composable
fun AddListingPage(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var loading by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        imageUri = uri
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Add a New Listing", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = { launcher.launch("image/*") }) {
            Text("Select Image")
        }

        imageUri?.let {
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = "Selected image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        if (loading) {
            CircularProgressIndicator()
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onBack, modifier = Modifier.weight(1f)) {
                Text("Cancel")
            }

            Button(
                onClick = {
                    coroutineScope.launch {
                        loading = true

                        try {
                            val imageUrl = imageUri?.let { uri ->
                                val filename = "${UUID.randomUUID()}.jpg"
                                val bytes = withContext(Dispatchers.IO) {
                                    context.contentResolver.openInputStream(uri)?.readBytes()
                                }

                                if (bytes != null) {
                                    SupabaseApi.client.storage
                                        .from("ImagesPublic") // Make sure your bucket exists
                                        .upload(filename, bytes)
                                    SupabaseApi.client.storage.from("ImagesPublic").publicUrl(filename)
                                } else null
                            }


                            val priceDouble = price.toDoubleOrNull() ?: 0.0
                            val newListing = NewListing(
                                name = name,
                                description = description,
                                price = priceDouble,
                                image = imageUrl
                            )

                            SupabaseApi.client
                                .from("listings")
                                .insert(newListing)

                            loading = false
                            onBack() // Navigate back after success

                        } catch (e: Exception) {
                            loading = false
                            e.printStackTrace()
                        }
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Add Listing")
            }
        }
    }
}

