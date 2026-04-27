package campa.david.thecheezery_davidcampa.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import campa.david.thecheezery_davidcampa.R
import campa.david.thecheezery_davidcampa.domain.Product
import campa.david.thecheezery_davidcampa.viewmodel.ProductsViewModel


@Composable
fun ShowProductsScreen(category: String, viewModel: ProductsViewModel) {
    ShowProducts(products = viewModel.productsListState, title = category)
}

@Composable
fun ShowProducts(products: List<Product>, title: String = "Products") {
    Column() {
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = title, fontSize = 30.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(products) { product ->
                ProductItem(product)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    // Preview now uses a stateless Composable with dummy data to avoid ViewModel instantiation issues
    val dummyProducts = listOf(
        Product(name = "Chocolate Cake", price = 15.0f, description = "Delicious chocolate cake"),
        Product(name = "Muffin", price = 5.0f, description = "Freshly baked muffin")
    )
    ShowProducts(products = dummyProducts)
}

@Composable
fun ProductItem(product: Product){
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
        Image(painter = painterResource(R.drawable.muffin), contentDescription = "muffin")
        Column(modifier = Modifier.fillMaxWidth(0.7f)) {
            Text("${product.name}")
            Text("${product.description}")
        }
        Text("$${product.price}")
    }
}


