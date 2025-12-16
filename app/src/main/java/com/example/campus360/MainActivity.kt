package com.example.campus360

import android.os.Bundle
import com.example.campus360.data.dao.InMemoryRoomDao
import com.example.campus360.data.model.Room
import androidx.activity.ComponentActivity
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.text.font.FontWeight
import androidx.activity.compose.setContent
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
// import androidx.compose.ui.tooling.preview.Preview
import com.example.campus360.ui.theme.Campus360Theme
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
// import kotlinx.coroutines.launch
// import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
// import androidx.compose.foundation.layout.fillMaxHeight
// import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
// import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import androidx.navigation.NavController
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Campus360Theme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        HomeScreen(navController)
                    }
                    composable("searchForRoom") {
                        SearchForRoomScreen(navController)
                    }
                    composable("path") {
                        PathScreen(navController)
                    }
                }
            }
        }
    }
}


@Composable
fun MyButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF006B5F),
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            fontSize = 40.sp
        )
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold (
        containerColor = Color(0xFFF8F8F8)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
        ) {

            Text(
                text = "Welcome to BTH",
                color = Color(0xFF006B5F),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 32.dp)
            )
            Image(
                painter = painterResource(R.drawable.campus360_logo),
                contentDescription = "Campus360 logo",
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(220.dp)
                    .alpha(0.7f),
                contentScale = ContentScale.Fit
            )

            // Search buttons
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MyButton("Search for room") {
                    navController.navigate("searchForRoom")
                }

                MyButton("Choose a path") {
                    navController.navigate("path")
                }
            }
        }
    }
}


@Composable
fun PathScreen(navController: NavController) {
    var start by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF20EF)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(30.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {


            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006B5F),
                    contentColor = Color.White
                )
            ) {
                Text("Back", fontSize = 20.sp)
            }


            // Center content
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                OutlinedTextField(
                    value = start,
                    onValueChange = { start = it },
                    placeholder = {
                        Text("Choose a start",
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )},
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 22.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )

                OutlinedTextField(
                    value = destination,
                    onValueChange = { destination = it },
                    placeholder = {
                        Text("Choose a destination",
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                        )},
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 22.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )

                // Go! button
                MyButton("Go!") {
                    // Implement A* later (or BFS maybe?)
                }
            }

            // Spacer
            Box(modifier = Modifier.height(1.dp))
        }
    }
}



@Composable
fun SearchForRoomScreen(navController: NavController) {
    val roomDao = remember { InMemoryRoomDao() }
    var roomName by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<Room?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(30.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Back button (top)
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006B5F),
                    contentColor = Color.White
                )
            ) {
                Text("Back", fontSize = 20.sp)
            }

            // Center content
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                OutlinedTextField(
                    value = roomName,
                    onValueChange = {
                        roomName = it
                        errorMessage = null
                        result = null
                    },
                    placeholder = {
                        Text(
                            "Search for a room",
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 22.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )
                MyButton("Search") {
                    val room = roomDao.getRoomByName(roomName)

                    if (room == null) {
                        result = null
                        errorMessage = "Room \"$roomName\" doesn't exist"
                    } else {
                        errorMessage = null
                        result = room
                    }
                }

                errorMessage?.let {
                    Text(text = it, color = Color.Red)
                }

                result?.let { room ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFE0F2F1) // light teal
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = room.name,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            InfoRow("Building", room.building.toString())
                            InfoRow("Floor", room.floor.toString())
                            InfoRow(
                                "Wheelchair accessible",
                                if (room.wheelchairAccessible) "Yes" else "No"
                            )
                        }
                    }
                }
            }

            Box(modifier = Modifier.height(1.dp))
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            color = Color.Gray
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
