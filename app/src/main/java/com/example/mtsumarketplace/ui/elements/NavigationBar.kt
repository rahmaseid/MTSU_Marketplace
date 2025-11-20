package com.example.mtsumarketplace.ui.elements

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Boy
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlaylistAddCircle
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun SongsScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Songs Screen")
    }
}




enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    PROFILE("Profile", "Profile", Icons.Default.Boy, "Profile"),
    LISTING("Listings", "Listings", Icons.Default.ShoppingBag, "Listings"),
    FAVORITES("Favorites", "Favorites", Icons.Default.ShoppingBag, "Favorites")

}

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier,
    onSignOut: () -> Unit
) {
    NavHost(
        navController,
        startDestination = startDestination.route
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    Destination.LISTING -> ListingPage(
                        modifier = modifier,
                        onAddListingClick = {
                            navController.navigate("AddListing")
                        }
                    )
                    Destination.PROFILE -> ProfilePage(
                        modifier = modifier,
                        onSignOut = onSignOut
                    )

                    Destination.FAVORITES -> FavoritesPage()
                }
            }
        }

        // AddListingPage route
        composable("AddListing") {
            AddListingPage(
                modifier = modifier,
                onBack = { navController.popBackStack() }
            )
        }
    }
}



@Composable
fun NavigationBar(modifier: Modifier = Modifier, onSignOut: () -> Unit) {
    val navController = rememberNavController()
    val startDestination = Destination.PROFILE
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                Destination.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        icon = {
                            Icon(destination.icon, contentDescription = destination.contentDescription)
                        },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { contentPadding ->
        AppNavHost(
            navController,
            startDestination,
            modifier = Modifier.padding(contentPadding),
            onSignOut = onSignOut
        )
    }
}

// [END android_compose_components_navigationbarexample]



@Composable
fun NavigationRail(modifier: Modifier = Modifier, onSignOut: () -> Unit) {
    val navController = rememberNavController()
    val startDestination = Destination.PROFILE
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Scaffold(modifier = modifier) { contentPadding ->
        NavigationRail(modifier = Modifier.padding(contentPadding)) {
            Destination.entries.forEachIndexed { index, destination ->
                NavigationRailItem(
                    selected = selectedDestination == index,
                    onClick = {
                        navController.navigate(route = destination.route)
                        selectedDestination = index
                    },
                    icon = {
                        Icon(destination.icon, contentDescription = destination.contentDescription)
                    },
                    label = { Text(destination.label) }
                )
            }
        }
        AppNavHost(
            navController,
            startDestination,
            modifier = Modifier.padding(contentPadding),
            onSignOut = onSignOut
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationTab(modifier: Modifier = Modifier, onSignOut: () -> Unit) {
    val navController = rememberNavController()
    val startDestination = Destination.PROFILE
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Scaffold(modifier = modifier) { contentPadding ->
        PrimaryTabRow(selectedTabIndex = selectedDestination, modifier = Modifier.padding(contentPadding)) {
            Destination.entries.forEachIndexed { index, destination ->
                Tab(
                    selected = selectedDestination == index,
                    onClick = {
                        navController.navigate(route = destination.route)
                        selectedDestination = index
                    },
                    text = {
                        Text(
                            text = destination.label,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }
        AppNavHost(
            navController,
            startDestination,
            modifier = Modifier.padding(contentPadding),
            onSignOut = onSignOut
        )
    }
}
