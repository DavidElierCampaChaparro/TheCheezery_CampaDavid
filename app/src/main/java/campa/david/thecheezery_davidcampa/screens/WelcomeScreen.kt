package campa.david.thecheezery_davidcampa.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import campa.david.thecheezery_davidcampa.R

@Composable
fun WelcomeScreen(onGetStartedClick: () -> Unit = {}) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF1B1116))) {
        Image(
            painter = painterResource(id = R.drawable.thecheezery),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(text = "Welcome to The Cheezery",
                color = Color.White, fontSize = 30.sp, textAlign = TextAlign.Center)

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Home of the most wonderful desserts ever seen (and tasted) by the human being.",
                color = Color.White, fontSize = 20.sp, textAlign = TextAlign.Center)

            Spacer(modifier = Modifier.height(60.dp))

            Button(onClick = onGetStartedClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFB030B0)
                ),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier.fillMaxWidth(0.7f).height(48.dp)) {
                Text(text = "Get started!", color = Color.White, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}
