package campa.david.thecheezery_davidcampa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import campa.david.thecheezery_davidcampa.data.DatabaseHelper
import campa.david.thecheezery_davidcampa.data.ProductDAO
import campa.david.thecheezery_davidcampa.domain.Product
import campa.david.thecheezery_davidcampa.screens.AddProductScreen
import campa.david.thecheezery_davidcampa.screens.MenuScreen
import campa.david.thecheezery_davidcampa.screens.ShowProductsScreen
import campa.david.thecheezery_davidcampa.viewmodel.ProductsViewModel
import campa.david.thecheezery_davidcampa.data.ComboDAO
import campa.david.thecheezery_davidcampa.screens.AddComboScreen
import campa.david.thecheezery_davidcampa.screens.CombosScreen
import campa.david.thecheezery_davidcampa.screens.WelcomeScreen
import campa.david.thecheezery_davidcampa.viewmodel.CombosViewModel
import campa.david.thecheezery_davidcampa.ui.theme.TheCheezery_DavidCampaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheCheezery_DavidCampaTheme {
                val context = LocalContext.current
                val dbHelper = remember { DatabaseHelper(context) }
                val productDao = remember { ProductDAO(dbHelper) }
                val comboDao = remember { ComboDAO(dbHelper) }
                
                val productsViewModel = remember { ProductsViewModel(productDao, context) }
                val combosViewModel = remember { CombosViewModel(comboDao, context) }
                
                val navController = rememberNavController()

                Box(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "welcome") {
                        composable("welcome") {
                            WelcomeScreen(onGetStartedClick = { navController.navigate("menu") })
                        }
                        
                        composable("menu") {
                            MenuScreen(onCategoryClick = { category ->
                                    if (category == "Combos") {
                                        combosViewModel.getAllCombos()
                                        navController.navigate("combos")
                                    } else {
                                        productsViewModel.getProductsByType(category)
                                        navController.navigate("products/$category")
                                    }
                                },
                                onAddProductClick = { navController.navigate("add_product") }
                            )
                        }
                        
                        composable("combos") {
                            CombosScreen(
                                viewModel = combosViewModel,
                                onAddComboClick = {
                                    productsViewModel.getAllProducts()
                                    navController.navigate("add_combo")
                                }
                            )
                        }
                        
                        composable("add_combo") {
                            AddComboScreen(productsViewModel = productsViewModel, onSaveCombo = { combo, productIds ->
                                    combosViewModel.saveCombo(combo, productIds)
                                    navController.popBackStack()
                                }
                            )
                        }
                        
                        composable("products/{category}", arguments = listOf(navArgument("category") { defaultValue = "" })) { backStackEntry ->
                            val category = backStackEntry.arguments?.getString("category") ?: ""
                            ShowProductsScreen(category = category, viewModel = productsViewModel)
                        }
                        
                        composable("add_product") { AddProductScreen(onSaveProduct = { name, price, image, description, type ->
                                productsViewModel.saveProduct(Product(name = name, price = price, image = image, description = description, type = type))
                                navController.popBackStack()
                            })
                        }
                    }
                }
            }
        }
    }
}
