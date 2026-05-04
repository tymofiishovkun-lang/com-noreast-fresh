package com.noreast.fresh.ui.composable.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.noreast.fresh.R
import com.noreast.fresh.data.model.Product
import com.noreast.fresh.data.model.ProductCategory
import com.noreast.fresh.ui.composable.shared.XQLIContentWrapper
import com.noreast.fresh.ui.composable.shared.XQLIEmptyView
import com.noreast.fresh.ui.state.DataUiState
import com.noreast.fresh.ui.theme.XQLIAccent
import com.noreast.fresh.ui.theme.XQLIBackground
import com.noreast.fresh.ui.theme.XQLIBorder
import com.noreast.fresh.ui.theme.XQLIMuted
import com.noreast.fresh.ui.theme.XQLIPrimary
import com.noreast.fresh.ui.theme.XQLISurface
import com.noreast.fresh.ui.viewmodel.ProductViewModel
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = koinViewModel(),
    onNavigateToProductDetails: (productId: Int) -> Unit,
) {
    val productsState by viewModel.productsState.collectAsState()

    HomeContent(
        productsState = productsState,
        modifier = modifier,
        onNavigateToProductDetails = onNavigateToProductDetails,
        onAddProductToCart = viewModel::addToCart,
    )
}

@Composable
private fun HomeContent(
    productsState: DataUiState<List<Product>>,
    modifier: Modifier = Modifier,
    onNavigateToProductDetails: (productId: Int) -> Unit,
    onAddProductToCart: (productId: Int) -> Unit,
) {
    var searchQuery by remember { mutableStateOf("") }
    var showSearch by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<ProductCategory?>(null) }

    Column(modifier = modifier.fillMaxSize().background(XQLIBackground)) {
        // Top bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "NorEast Fresh", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = XQLIPrimary)
                Text(text = "Fresh produce daily", fontSize = 12.sp, color = XQLIMuted)
            }
            IconButton(onClick = { showSearch = !showSearch }) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = XQLIPrimary)
            }
        }

        if (showSearch) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search products...", color = XQLIMuted) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = XQLIAccent,
                    unfocusedBorderColor = XQLIBorder,
                    focusedTextColor = XQLIPrimary,
                    unfocusedTextColor = XQLIPrimary
                ),
                singleLine = true
            )
        }

        XQLIContentWrapper(
            dataState = productsState,
            modifier = Modifier.weight(1f),
            dataPopulated = {
                val allProducts = (productsState as DataUiState.Populated).data
                val filtered = allProducts
                    .filter { if (searchQuery.isBlank()) true else it.title.contains(searchQuery, ignoreCase = true) }
                    .filter { if (selectedCategory == null) true else it.category == selectedCategory }

                ProductListContent(
                    products = allProducts,
                    filteredProducts = filtered,
                    selectedCategory = selectedCategory,
                    onCategorySelected = { cat -> selectedCategory = if (selectedCategory == cat) null else cat },
                    onNavigateToProductDetails = onNavigateToProductDetails,
                    onAddProductToCart = onAddProductToCart
                )
            },
            dataEmpty = {
                XQLIEmptyView(
                    primaryText = stringResource(R.string.products_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ProductListContent(
    products: List<Product>,
    filteredProducts: List<Product>,
    selectedCategory: ProductCategory?,
    onCategorySelected: (ProductCategory) -> Unit,
    onNavigateToProductDetails: (Int) -> Unit,
    onAddProductToCart: (Int) -> Unit,
) {
    val featuredProducts = products.take(4)
    val pagerState = rememberPagerState(pageCount = { featuredProducts.size })

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            val next = (pagerState.currentPage + 1) % featuredProducts.size
            pagerState.animateScrollToPage(next)
        }
    }

    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 16.dp)) {
        // Hero banner
        item {
            Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                HorizontalPager(state = pagerState) { page ->
                    val product = featuredProducts[page]
                    Card(
                        modifier = Modifier.fillMaxWidth().height(180.dp).clickable { onNavigateToProductDetails(product.id) },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Box {
                            AsyncImage(
                                model = product.imageUrl,
                                contentDescription = product.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(modifier = Modifier.fillMaxSize().background(Color(0x66000000)))
                            Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                                Text(text = product.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(text = "£%.2f".format(product.price), color = XQLIAccent, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            }
                        }
                    }
                }
                // Dot indicators
                Row(modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp), horizontalArrangement = Arrangement.Center) {
                    repeat(featuredProducts.size) { index ->
                        Box(
                            modifier = Modifier.padding(horizontal = 3.dp)
                                .size(if (pagerState.currentPage == index) 8.dp else 6.dp)
                                .clip(CircleShape)
                                .background(if (pagerState.currentPage == index) XQLIAccent else Color.White.copy(alpha = 0.6f))
                        )
                    }
                }
            }
        }

        // Category filters
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ProductCategory.entries) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { onCategorySelected(category) },
                        label = { Text(stringResource(category.titleRes), fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = XQLIAccent,
                            selectedLabelColor = Color.White,
                            containerColor = XQLISurface,
                            labelColor = XQLIPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedCategory == category,
                            borderColor = XQLIBorder,
                            selectedBorderColor = XQLIAccent
                        )
                    )
                }
            }
        }

        // Section title
        item {
            Text(
                text = if (selectedCategory != null) stringResource(selectedCategory.titleRes) else "All Products",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = XQLIPrimary,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }

        // Product grid (2 columns via pairs)
        val rows = filteredProducts.chunked(2)
        items(rows) { rowProducts ->
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowProducts.forEach { product ->
                    ProductCard(
                        product = product,
                        modifier = Modifier.weight(1f),
                        onNavigateToProductDetails = onNavigateToProductDetails,
                        onAddProductToCart = onAddProductToCart
                    )
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier,
    onNavigateToProductDetails: (Int) -> Unit,
    onAddProductToCart: (Int) -> Unit,
) {
    Card(
        modifier = modifier.clickable { onNavigateToProductDetails(product.id) },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = XQLISurface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(text = product.title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = XQLIPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "£%.2f".format(product.price), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = XQLIAccent)
                    IconButton(
                        onClick = { onAddProductToCart(product.id) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Add to cart", tint = XQLIAccent, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}
