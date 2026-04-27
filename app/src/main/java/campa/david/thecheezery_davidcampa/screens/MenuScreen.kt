package campa.david.thecheezery_davidcampa.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import campa.david.thecheezery_davidcampa.R
import campa.david.thecheezery_davidcampa.ui.theme.*

@Composable
fun MenuScreen(onCategoryClick: (String) -> Unit, onAddProductClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(30.dp))
        Image(painter = painterResource(id = R.drawable.grupo_2), contentDescription = "Logo")
        Spacer(modifier = Modifier.height(30.dp))

        Row(modifier = Modifier.fillMaxWidth().height(100.dp).padding(horizontal = 20.dp)) {
            Button(
                onClick = { onCategoryClick("Hot drinks") },
                modifier = Modifier.weight(1f).fillMaxHeight().background(firstGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Hot drinks", color = Color.White, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.width(2.dp))

            Button(
                onClick = { onCategoryClick("Cold drinks") },
                modifier = Modifier.weight(1f).fillMaxHeight().background(firstGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Cold drinks", color = Color.White, fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        Row(modifier = Modifier.fillMaxWidth().height(100.dp).padding(horizontal = 20.dp)) {
            Button(onClick = { onCategoryClick("Salties") },
                modifier = Modifier.weight(1f).fillMaxHeight().background(secondGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Salties", color = Color.White, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.width(4.dp))

            Button(
                onClick = { onCategoryClick("Sweets") },
                modifier = Modifier.weight(1f).fillMaxHeight().background(secondGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Sweets", color = Color.White, fontSize = 18.sp)
            }
        }
        Spacer(modifier = Modifier.height(2.dp))

        Row(modifier = Modifier.fillMaxWidth().height(110.dp).padding(horizontal = 20.dp)) {
            Button(onClick = { onCategoryClick("Combos") },
                modifier = Modifier.weight(1f).fillMaxHeight().background(thirdGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Combos", color = Color.White, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.width(2.dp))

            Button(onClick = { onAddProductClick() }, modifier = Modifier.weight(1f).fillMaxHeight().background(thirdGradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RectangleShape,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = "Add new product", color = Color.White, fontSize = 18.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
}
