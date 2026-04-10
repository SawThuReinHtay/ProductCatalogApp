package com.example.productcatalogapp.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.productcatalogapp.model.Product
import com.example.productcatalogapp.viewmodel.ProductDetailViewModel

@Composable
fun ProductDetailScreen(
    viewModel: ProductDetailViewModel,
    productId: Int,
) {

    val product by viewModel.product.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()


    // Load data once
    LaunchedEffect(Unit) {
        viewModel.loadProductById(productId)
    }

    when {
        isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Unknown error")
            }
        }

        product != null -> {
            ProductDetailContent(product!!)
        }

        else -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No product data")
            }
        }
    }
}

@Composable
fun ProductDetailContent(product: Product) {
    var isReviewsExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(16.dp)
            .padding(bottom = 100.dp)
    ) {

        AsyncImage(
            model = product.thumbnail,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = product.title,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "${product.brand ?: "Unknown"} • ${product.category}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Text(
                text = "$${product.price}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            product.discountPercentage?.let {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "-$it%",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }



        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            product.availabilityStatus?.let {
                Spacer(modifier = Modifier.width(8.dp))

                Text(text = "•")

                Spacer(modifier = Modifier.width(8.dp))

                Text(text = it)
            }
            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "•")

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "Stock: ${product.stock}")


        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Reviews (${product.reviews.size})",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Rating star",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = "${product.rating}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }



        val pagerState = rememberPagerState(
            pageCount = { product.reviews.size }
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp) // slightly reduced
        ) { page ->

            val review = product.reviews[page]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp), // reduce vertical padding
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    Text(
                        text = review.reviewerName,
                        style = MaterialTheme.typography.titleSmall
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Rating star",
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = review.rating.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = review.comment,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 3
                    )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(product.reviews.size) { index ->
                Text(
                    text = if (pagerState.currentPage == index) "●" else "○",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Images (${product.images.size})",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "${pagerState.currentPage + 1}/${product.images.size}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        val pagerState2 = rememberPagerState(
            pageCount = { product.images.size }
        )

        HorizontalPager(
            state = pagerState2,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) { page ->

            val image = product.images[page]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                AsyncImage(
                    model = image,
                    contentDescription = "Product image",
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(product.images.size) { index ->
                Text(
                    text = if (pagerState2.currentPage == index) "●" else "○",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExpandableSection(title = "Specifications") {

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {

                Text("Brand: ${product.brand}")
                Text("Category: ${product.category}")
                Text("Stock: ${product.stock}")
                Text("SKU: ${product.sku ?: "N/A"}")


            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExpandableSection(title = "Shipping Information") {
            Text(product.shippingInformation ?: "Standard shipping available")

            Spacer(modifier = Modifier.height(2.dp))

            Text("Minimum Order Quantity: ${product.minimumOrderQuantity ?: "Not Specified"}")
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExpandableSection(title = "Warranty & Returns") {

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {

                Text(product.warrantyInformation ?: "No warranty info")

                Text(product.returnPolicy ?: "Standard return policy applies")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExpandableSection(title = "Product Meta") {

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

                Text("Barcode: ${product.meta?.barcode}")

                Text("Created: ${product.meta?.createdAt}")
                Text("Updated: ${product.meta?.updatedAt}")

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "QR Code",
                    style = MaterialTheme.typography.titleSmall
                )

                AsyncImage(
                    model = product.meta?.qrCode,
                    contentDescription = "QR Code",
                    modifier = Modifier.size(120.dp)
                )
            }
        }

    }
}

@Composable
fun ExpandableSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = if (expanded) "▲" else "▼"
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(10.dp))
                content()
            }
        }
    }
}