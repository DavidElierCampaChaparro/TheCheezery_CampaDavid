package campa.david.thecheezery_davidcampa.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import campa.david.thecheezery_davidcampa.domain.Combo
import campa.david.thecheezery_davidcampa.viewmodel.CombosViewModel

@Composable
fun CombosScreen(viewModel: CombosViewModel, onAddComboClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = "Combos", fontSize = 30.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onAddComboClick) {
            Text("Add New Combo")
        }

        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.combosListState) { combo ->
                ComboItem(combo)
            }
        }
    }
}

@Composable
fun ComboItem(combo: Combo) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = combo.name, fontSize = 20.sp)
            Text(text = "Price: $${combo.price}")
            Text(text = "Products: ${combo.products.joinToString { it.name }}")
        }
    }
}
