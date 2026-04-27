package campa.david.thecheezery_davidcampa.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import campa.david.thecheezery_davidcampa.domain.Combo
import campa.david.thecheezery_davidcampa.domain.Product
import campa.david.thecheezery_davidcampa.viewmodel.ProductsViewModel

@Composable
fun AddComboScreen(productsViewModel: ProductsViewModel, onSaveCombo: (Combo, List<Int>) -> Unit) {
    var name by remember { mutableStateOf("") }
    var priceField by remember { mutableStateOf("") }
    val selectedProductIds = remember { mutableStateListOf<Int>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = "Add New Combo", fontSize = 30.sp)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Combo Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = priceField,
            onValueChange = { priceField = it },
            label = { Text("Price") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Select Products:", fontSize = 20.sp)

        LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
            items(productsViewModel.productsListState) { product ->
                Row(modifier = Modifier.fillMaxWidth().clickable {
                            if (selectedProductIds.contains(product.id)) {
                                selectedProductIds.remove(product.id)
                            } else {
                                selectedProductIds.add(product.id)
                            }
                        }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = selectedProductIds.contains(product.id), onCheckedChange = null)
                    Text(text = product.name, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val price = priceField.toFloatOrNull() ?: 0f
                val newCombo = Combo(name = name, price = price)
                onSaveCombo(newCombo, selectedProductIds.toList())
            }
        ) {
            Text("Save Combo")
        }
    }
}
