package campa.david.thecheezery_davidcampa.viewmodel

import android.accessibilityservice.GestureDescription
import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import campa.david.thecheezery_davidcampa.data.DatabaseHelper
import campa.david.thecheezery_davidcampa.data.ProductDAO
import campa.david.thecheezery_davidcampa.domain.Product
import kotlinx.coroutines.launch

class ProductsViewModel (private val dao:ProductDAO, private val context: Context): ViewModel(){

    var productsListState by mutableStateOf(listOf<Product>())

    fun saveProduct(product: Product){
        val newProduct = dao.insertProduct(product)
        if(newProduct != -1L){
            Toast.makeText(context, "Product saved", Toast.LENGTH_SHORT).show()
            getAllProducts()
        }else{
            Toast.makeText(context, "Error saving product", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllProducts(){
        productsListState = dao.getAllProducts()
    }

    fun getProductsByType(type: String) {
        productsListState = dao.getProductsByType(type)
    }
}