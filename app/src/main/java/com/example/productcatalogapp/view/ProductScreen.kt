package com.example.productcatalogapp.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.productcatalogapp.model.Product
import com.example.productcatalogapp.viewmodel.ProductUiState
import com.example.productcatalogapp.viewmodel.ProductViewModel

@Composable
fun ProductScreen(innerPadding: PaddingValues, navController: NavController, viewModel: ProductViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val refreshing = uiState is ProductUiState.Loading
    val pullToRefreshState = rememberPullToRefreshState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())
    val favoriteIds = favorites.map { it.id }.toSet()

    val filteredProducts = when (uiState) {
        is ProductUiState.Success -> {
            val products = (uiState as ProductUiState.Success).products

            if (searchQuery.isEmpty()) products
            else products.filter {
                it.title.contains(searchQuery, ignoreCase = true)
            }
        }
        else -> emptyList()
    }

    PullToRefreshBox(
        isRefreshing = refreshing,
        onRefresh = { viewModel.refreshProducts() }, // call refresh in ViewModel
        state = pullToRefreshState,
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        when (uiState) {
            is ProductUiState.Loading -> Text("")
            is ProductUiState.Error -> Text("Error: ${(uiState as ProductUiState.Error).message}")
            is ProductUiState.Success -> {
                val products = (uiState as ProductUiState.Success).products
                Column(modifier = Modifier.fillMaxSize()) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        placeholder = { Text("Search products...") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search"
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            cursorColor = MaterialTheme.colorScheme.primary,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                    LazyColumn {
                        items(filteredProducts) { product ->
                            ProductItem(
                                product = product,
                                isFavorite = favoriteIds.contains(product.id),
                                onClick = {
                                    navController.navigate("productDetail/${product.id}")
                                },
                                onFavoriteClick = {
                                    viewModel.toggleFavorite(product)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun ProductItem(product: Product,onClick: () -> Unit,isFavorite: Boolean, onFavoriteClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp),verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = product.thumbnail,
                contentDescription = product.title,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceBetween) {
                Text(product.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.height(48.dp))
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(0.9f),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text("$${product.price}", style = MaterialTheme.typography.bodyMedium)
                    Text("Stock: ${product.stock}", style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.width(120.dp))
                }
            }
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (isFavorite)
                        Icons.Filled.Favorite
                    else
                        Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}