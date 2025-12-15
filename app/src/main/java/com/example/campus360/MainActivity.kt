package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.campus360.ui.theme.Campus360Theme
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.sp

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Campus360Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(30.dp)
                    ) {

                        // 🔹 LOGO (CENTER)
                        Image(
                            painter = painterResource(id = R.drawable.logo),
                            contentDescription = "BTH Logo",
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(200.dp)
                        )

                        // 🔹 BUTTONS (BOTTOM)
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomCenter),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            MyButton("Home", "Clicked 'Home'")
                            MyButton("Choose a path", "Clicked 'Path'")
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun MyButton(
    defaultText: String,
    clickedText: String
) {
    var text by remember { mutableStateOf(defaultText) }
    val scope = rememberCoroutineScope()

    Button(
        onClick = {
            text = clickedText
            scope.launch {
                kotlinx.coroutines.delay(2000)
                text = defaultText
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),   // ← adjust size here
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF006B5F),
            contentColor = Color.White
        )
    ) {
        Text(
            text,
            fontSize = 40.sp
        )
    }
}



/* @Preview(showBackground = true)
@Composable
fun PreviewButton() {
    Campus360Theme {
        myButton()
    }
} */