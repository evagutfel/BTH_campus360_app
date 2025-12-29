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

import androidx.compose.foundation.background //To use background
import androidx.compose.material3.Icon //Icon
import androidx.compose.foundation.layout.width //width
import androidx.compose.ui.BiasAlignment
import androidx.compose.foundation.clickable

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
                    composable("pointsOfInterest") {
                        PointsOfInterestScreen(navController)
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
            .height(64.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF006B5F),
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            fontSize = 30.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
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
                    .align(BiasAlignment(0f, -0.35f))
                    .size(220.dp)
                    .alpha(0.7f),
                contentScale = ContentScale.Fit
            )

            // Search buttons
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MyButton("Search for room") {
                    navController.navigate("searchForRoom")
                }

                MyButton("Choose a path") {
                    navController.navigate("path")
                }

                MyButton("Points of Interest") {
                    navController.navigate("pointsOfInterest")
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

@Composable
fun PointsOfInterestScreen(navController: NavController) {
    Scaffold(
        topBar = {
            Column(modifier = Modifier.fillMaxWidth().background(Color(0xFF006B5F))) {

                Text(
                    text = "Campus360",
                    color = Color.White,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(16.dp).align(Alignment.CenterHorizontally)
                )

                Row(
                    modifier = Modifier.fillMaxWidth().background(Color.White).padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    // Star icon for POI
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(id = R.drawable.star_icon),
                            contentDescription = "Favorites",
                            tint = Color(0xFF006B5F),
                            modifier = Modifier.size(35.dp)
                        )
                        Box(modifier = Modifier.width(40.dp).height(2.dp).background(Color(0xFF006B5F)))
                    }

                    // Buildings icon
                    Icon(
                        painter = painterResource(id = R.drawable.build_icon),
                        contentDescription = "Buildings",
                        tint = Color.Gray,
                        modifier = Modifier.size(45.dp)
                    )

                    // Settings icon
                    Icon(
                        painter = painterResource(id = R.drawable.settings_icon),
                        contentDescription = "Settings",
                        tint = Color.Gray,
                        modifier = Modifier.size(55.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // Back button
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                Text("Back", fontSize = 18.sp)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                POIListItem(R.drawable.reception_icon, "Reception"){ /*What it would do if it's clicked*/}
                POIListItem(R.drawable.erikson_icon, "Eriksson Lab"){}
                POIListItem(R.drawable.starbucks_icon, "Starbucks Machine"){}
                POIListItem(R.drawable.cafeteria_icon, "Cafeteria"){}
                POIListItem(R.drawable.library_icon, "Library"){}
            }

            // "+" button
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 20.dp, bottom = 16.dp)
            ) {
                Icon(
                    painterResource(android.R.drawable.ic_input_add),
                    contentDescription = null,
                    modifier = Modifier.size(45.dp),
                    tint = Color(0xFF006B5F)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { /* Action to do when pushed*/ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(25.dp),
                    modifier = Modifier.height(50.dp)
                ) {
                    Text("Point of Interest", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun POIListItem(iconRes: Int, name: String,onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(50.dp),
            tint = Color(0xFF006B5F)
        )
        Spacer(modifier = Modifier.width(25.dp))
        Text(
            text = name,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF006B5F)
        )
    }
}