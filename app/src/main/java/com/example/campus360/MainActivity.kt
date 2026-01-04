package com.example.campus360

import android.graphics.Bitmap
import android.os.Bundle
import com.example.campus360.data.dao.InMemoryRoomDao
import com.example.campus360.data.model.Room
import androidx.activity.ComponentActivity
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.layout.size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import com.example.campus360.utils.loadPdfAsBitmap
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.text.font.FontWeight
import androidx.activity.compose.setContent
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.campus360.ui.theme.Campus360Theme
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.foundation.border
import androidx.compose.material3.Icon //Icon
import androidx.compose.foundation.layout.width //width
import androidx.compose.ui.BiasAlignment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.getValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.testTag
import com.example.campus360.data.viewmodel.NavigationViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campus360.data.navigation.DirectionIcon
import com.example.campus360.data.navigation.DirectionStep
import com.example.campus360.data.navigation.PathInstructionBuilder
import androidx.compose.ui.platform.testTag

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Campus360Theme {
                val navController = rememberNavController()
                val navigationViewModel: NavigationViewModel = viewModel()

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
                        PathScreen(navController,   navigationViewModel)
                    }
                    composable("pointsOfInterest") {
                        PointsOfInterestScreen(navController, navigationViewModel)
                    }
                    composable("navigationScreen") {
                        val startRoom = navigationViewModel.startRoom
                        val destinationRoom = navigationViewModel.destinationRoom
                        if (startRoom != null && destinationRoom != null) {
                            NavigationScreen(
                                navController,
                                startRoom,
                                destinationRoom,
                                navigationViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun MyButton(
                text: String,
        modifier: Modifier=Modifier,
    onClick: () -> Unit
    ) {
        Button(
            onClick = onClick,
        modifier = modifier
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
                    .testTag("home_title")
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
                MyButton("Search for room",modifier=Modifier.testTag("search_room_button")) {

                    navController.navigate("searchForRoom")
                }

                MyButton("Choose a path") {
                    navController.navigate("path")
                }

                MyButton("Explore campus") {
                    navController.navigate("pointsOfInterest")
                }
            }
        }
    }
}


@Composable
fun PathScreen(navController: NavController, navigationViewModel: NavigationViewModel) {
    val roomDao = remember { InMemoryRoomDao() }
    val scope = rememberCoroutineScope()

    var pathErrorMessage by remember { mutableStateOf<String?>(null) }
    var pathResult by remember { mutableStateOf<String?>(null) }

    var start by remember { mutableStateOf(navigationViewModel.startRoom?.name ?: "") }
    var destination by remember { mutableStateOf(navigationViewModel.destinationRoom?.name ?: "") }

    var enforceAccessibility by remember { mutableStateOf(false) } // <-- Move here

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF8F8F8)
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
                modifier = Modifier.testTag("backButtonPath"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006B5F),
                    contentColor = Color.White
                )
            ) {
                Text("Back", fontSize = 20.sp)
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Wheelchair-bound?", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(12.dp))

                    Switch(
                        checked = navigationViewModel.isWheelchairBound,

                        onCheckedChange = { newValue ->
                            navigationViewModel.isWheelchairBound = newValue
                        },

                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFF006B5F),
                            uncheckedThumbColor = Color.Gray
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = start,
                    onValueChange = {
                        start = it
                        pathErrorMessage = null
                        pathResult = null
                    },
                    placeholder = { Text("Choose a start", fontSize = 20.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 22.sp, textAlign = TextAlign.Center),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .testTag("startRoomFieldPath")
                )

                OutlinedTextField(
                    value = destination,
                    onValueChange = {
                        destination = it
                        pathErrorMessage = null
                        pathResult = null
                    },
                    placeholder = { Text("Choose a destination", fontSize = 20.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 22.sp, textAlign = TextAlign.Center),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .testTag("destinationRoomFieldPath")

                )

                fun confirmPathAndNavigate(startRoom: Room, destRoom: Room) {
                    pathErrorMessage = null
                    pathResult = "Path found from \"${startRoom.name}\" to \"${destRoom.name}\"!"


                    navigationViewModel.setRooms(startRoom, destRoom)

                    scope.launch {
                        delay(1500)
                        navController.navigate("navigationScreen")
                    }
                }

                MyButton("Go!", modifier=Modifier.testTag("goButtonPath")) {
                    val startRoom = roomDao.getRoomByName(start)
                    val destRoom = roomDao.getRoomByName(destination)

                    when {
                        startRoom == null && destRoom == null -> {
                            pathResult = null
                            pathErrorMessage = "Rooms \"$start\" and \"$destination\" don't exist"
                        }
                        startRoom == null -> {
                            pathResult = null
                            pathErrorMessage = "Room \"$start\" doesn't exist"
                        }
                        destRoom == null -> {
                            pathResult = null
                            pathErrorMessage = "Room \"$destination\" doesn't exist"
                        }
                        navigationViewModel.isWheelchairBound -> {
                            val inaccessibleRooms = mutableListOf<String>()
                            if (!startRoom.wheelchairAccessible) inaccessibleRooms.add(startRoom.name)
                            if (!destRoom.wheelchairAccessible) inaccessibleRooms.add(destRoom.name)

                            if (inaccessibleRooms.isNotEmpty()) {
                                pathResult = null
                                pathErrorMessage = "Room${if (inaccessibleRooms.size > 1) "s" else ""} ${inaccessibleRooms.joinToString(" and ")} not accessible by wheelchair"
                                return@MyButton
                            }

                            // If wheelchair active and rooms accesibles
                            confirmPathAndNavigate(startRoom, destRoom)
                        }

                        else -> {
                            // If wheelchair NOT active, normal:
                            confirmPathAndNavigate(startRoom, destRoom)
                        }
                    }
                }

                pathErrorMessage?.let {
                    Text(text = it, color = Color.Red)
                }

                pathResult?.let { path ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFE0F2F1) // light teal
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Path Found",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(text = path)
                        }
                    }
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

            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006B5F),
                    contentColor = Color.White
                ),modifier = Modifier.testTag("backButtonSearch")
            ) {
                Text("Back", fontSize = 20.sp)
            }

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
                MyButton("Search",modifier=Modifier) {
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
                            InfoRow("Size", room.size.toString())
                            InfoRow("Type", room.type.toString())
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
data class FavoritePOI(val name: String, val iconRes: Int)

@Composable
fun PointsOfInterestScreen(navController: NavController, navigationViewModel: NavigationViewModel) {
    val roomDao = remember { InMemoryRoomDao() }

    val favorites = remember {
        mutableStateListOf(
            FavoritePOI("Reception", R.drawable.reception_icon),
            FavoritePOI("Ericsson Lab", R.drawable.erikson_icon),
            FavoritePOI("Starbucks Machine", R.drawable.starbucks_icon),
            FavoritePOI("Cafeteria", R.drawable.cafeteria_icon),
            FavoritePOI("Library", R.drawable.library_icon)
        )
    }

    var isSearching by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedRoomName by remember { mutableStateOf<String?>(null) }

    var currentMode by remember { mutableStateOf("HUB") }// "POI", "BUILDINGS", "FLOORS", "ROOM_LIST", "SETTINGS"
    var selectedBuilding by remember { mutableStateOf("") }
    var selectedFloor by remember { mutableStateOf("") }

    var selectedRoomObject by remember { mutableStateOf<Room?>(null) }
    var selectedType by remember { mutableStateOf("") }

    // Filtered list depending on what we write
    val filteredRooms = if (searchQuery.isEmpty()) emptyList()
    else roomDao.getAllRooms().filter { it.name.contains(searchQuery, ignoreCase = true) }


    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF006B5F))
            ) {

                Text(
                    text = "Campus360",
                    color = Color.White,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Star icon for POI
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(id = R.drawable.star_icon),
                            contentDescription = "Favorites",
                            tint = if (currentMode == "POI") Color(0xFF006B5F) else Color.Gray,
                            modifier = Modifier
                                .size(35.dp)
                                .clickable {
                                    currentMode = "POI"
                                    isSearching = false
                                }
                        )
                        if (currentMode == "POI") {
                            Box(
                                modifier = Modifier
                                    .width(40.dp)
                                    .height(1.dp)
                                    .background(Color(0xFF006B5F))
                            )
                        }
                        else {
                            Spacer(modifier = Modifier.height(2.dp))
                        }
                    }

                    // Buildings icon
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(id = R.drawable.build_icon),
                            contentDescription = "Buildings",
                            tint = if (currentMode == "BUILDING_OPTIONS" ) Color(0xFF006B5F) else Color.Gray,
                            modifier = Modifier
                                .size(45.dp)
                                .clickable {
                                    currentMode = "BUILDING_OPTIONS"
                                    isSearching = false
                                    selectedBuilding = ""
                                    selectedFloor = ""
                                }
                        )
                        if (currentMode == "BUILDING_OPTIONS") {
                            Box(
                                modifier = Modifier
                                    .width(40.dp)
                                    .height(2.dp)
                                    .background(Color(0xFF006B5F))
                            )
                        }
                    }

                    // Settings icon
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(id = R.drawable.settings_icon),
                            contentDescription = "Settings",

                            tint = if (currentMode == "SETTINGS") Color(0xFF006B5F) else Color.Gray,
                            modifier = Modifier
                                .size(55.dp)
                                .clickable {
                                    currentMode = "SETTINGS"
                                }
                        )

                        if (currentMode == "SETTINGS") {
                            Box(
                                modifier = Modifier
                                    .width(40.dp)
                                    .height(2.dp)
                                    .background(Color(0xFF006B5F))
                            )
                        }
                    }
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
            //  BACK button
            Button(
                onClick = {
                    if (isSearching) isSearching = false
                    else {
                        when (currentMode) {

                            "SELECT_TYPE" -> currentMode = "BUILDING_OPTIONS" // If they are choosing type, it goes back to the options of filtering
                            "ROOM_DETAILS" -> {
                                if (selectedType.isNotEmpty()) currentMode = "ROOM_LIST_BY_TYPE"
                                else currentMode = "ROOM_LIST"
                            }

                            "ROOM_LIST_BY_TYPE" -> currentMode = "SELECT_TYPE"
                            "ROOM_LIST" -> currentMode = "FLOORS"
                            "FLOORS" -> currentMode = "BUILDINGS"
                            "BUILDINGS" -> currentMode = "BUILDING_OPTIONS"
                            "SETTINGS","POI", "BUILDING_OPTIONS" -> {
                                // We clean the data so next time they search it's empty
                                navigationViewModel.startRoom = null
                                navigationViewModel.destinationRoom = null
                                currentMode = "HUB"
                            }
                            else -> navController.popBackStack()
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                modifier = Modifier.padding(bottom = 24.dp)
                    .testTag("backButtonPOI")
            ) {
                Text("Back", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isSearching) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.weight(1f)
                            .testTag("SearchFieldPOI"),
                        placeholder = { Text("Search room...") }
                    )
                    Text(
                        "X",
                        Modifier
                            .padding(start = 8.dp)
                            .clickable { isSearching = false; searchQuery = "" },
                        fontSize = 24.sp, fontWeight = FontWeight.Bold
                    )
                }
                Column {
                    filteredRooms.forEach { room ->
                        Text(
                            room.name,
                            Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedRoomName = room.name
                                    isSearching = false
                                    searchQuery = ""
                                }
                                .padding(16.dp)
                        )
                    }
                }
            } else {
                when (currentMode) {
                    "POI" -> {
                        Column(modifier = Modifier.fillMaxSize()) {
                            if (selectedRoomName != null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp)
                                        .background(Color(0xFFEBEBEB)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        selectedRoomName!!,
                                        fontSize = 38.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF006B5F)
                                    )
                                }
                                Button(
                                    onClick = {
                                        favorites.add(
                                            FavoritePOI(
                                                selectedRoomName!!,
                                                R.drawable.star_icon
                                            )
                                        )
                                        selectedRoomName = null
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 16.dp),

                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(
                                            0xFF006B5F
                                        )
                                    )
                                ) {
                                    Text("ADD")
                                }
                            } else {
                                androidx.compose.foundation.lazy.LazyColumn(
                                    modifier = Modifier.weight(1f), // La lista ocupa el espacio disponible
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(favorites.size) { index ->
                                        val poi = favorites[index]
                                        POIListItem(
                                            iconRes = poi.iconRes,
                                            name = poi.name,
                                            onClick = {
                                                selectedRoomName = poi.name
                                            }
                                        )
                                    }

                                    // "+" last on list

                                    item {
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { isSearching = true }
                                                .padding(bottom = 16.dp)
                                        ) {
                                            Icon(
                                                painterResource(android.R.drawable.ic_input_add),
                                                contentDescription = null,
                                                modifier = Modifier.size(45.dp),
                                                tint = Color(0xFF006B5F)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Button(
                                                onClick = { isSearching = true },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = Color(
                                                        0xFF006B5F
                                                    )
                                                ),
                                                shape = androidx.compose.foundation.shape.RoundedCornerShape(
                                                    25.dp
                                                ),
                                                modifier = Modifier.height(50.dp)
                                                    .testTag("searchButtonPOI")
                                            ) {
                                                Text(
                                                    "Point of Interest",
                                                    color = Color.White,
                                                    fontSize = 24.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    "BUILDING_OPTIONS" -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Top
                        ) {
                            Text(
                                text = "Filtering BTH by...",
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF006B5F),
                                modifier = Modifier.padding(bottom = 48.dp)
                            )

                            MyButton(text = "Building and floor") {
                                currentMode = "BUILDINGS"
                            }

                            Spacer(modifier = Modifier.height(20.dp))


                            MyButton(text = "Room type") {
                                currentMode = "SELECT_TYPE"// Logic to filter the type of room
                            }
                        }
                    }

                    "SELECT_TYPE" -> {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(top = 40.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Select Room Type",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF006B5F)
                            )
                            Spacer(Modifier.height(20.dp))

                            val types = listOf("Classroom", "Computer Lab", "Office")
                            types.forEach { type ->
                                MyButton(text = type) {
                                    selectedType = type
                                    currentMode = "ROOM_LIST_BY_TYPE"
                                }
                                Spacer(Modifier.height(8.dp))
                            }
                        }
                    }

                    "ROOM_LIST_BY_TYPE" -> {
                        val rooms = roomDao.getRoomsByType(selectedType)
                        Text(
                            "Results for $selectedType",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        rooms.forEach { room ->
                            Text(
                                text = room.name,
                                fontSize = 24.sp,
                                color = Color(0xFF006B5F),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedRoomObject = room
                                        currentMode = "ROOM_DETAILS"
                                    }
                                    .padding(16.dp)
                            )
                        }
                    }

                    "BUILDINGS" -> {
                        Text("Select Building", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        val buildings = listOf("H", "G", "J")
                        buildings.forEach { bldg ->
                            MyButton(text = bldg) {
                                selectedBuilding = bldg
                                currentMode = "FLOORS"
                            }
                            Spacer(Modifier.height(8.dp))
                        }
                    }

                    "FLOORS" -> {
                        Text("Select Floor", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        listOf("1", "2", "3").forEach { floor ->
                            MyButton(text = "Floor $floor") {
                                selectedFloor = floor
                                currentMode = "ROOM_LIST"
                            }
                            Spacer(Modifier.height(8.dp))
                        }
                    }

                    "ROOM_LIST" -> {
                        val prefix = "$selectedBuilding$selectedFloor"
                        val rooms = roomDao.getAllRooms()
                            .filter { it.name.startsWith(prefix, ignoreCase = true) }

                        Text("Rooms in $prefix", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(10.dp))

                        rooms.forEach { room ->
                            Text(
                                room.name,
                                fontSize = 24.sp,
                                color = Color(0xFF006B5F),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedRoomObject = room
                                        currentMode = "ROOM_DETAILS"
                                    }
                                    .padding(16.dp),
                            )
                        }
                    }

                    "ROOM_DETAILS" -> {
                        selectedRoomObject?.let { room ->
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color(
                                            0xFFE0F2F1
                                        )
                                    ),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                                ) {
                                    Column(modifier = Modifier.padding(24.dp)) {
                                        Text(
                                            text = room.name,
                                            fontSize = 42.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF006B5F)
                                        )
                                        Spacer(modifier = Modifier.height(24.dp))

                                        InfoRow("Building", room.building.toString())
                                        InfoRow("Floor", room.floor.toString())
                                        InfoRow(
                                            "Wheelchair accessible",
                                            if (room.wheelchairAccessible) "Yes" else "No"
                                        )
                                        InfoRow("Size", room.size.toString())
                                        InfoRow("Type", room.type.toString())
                                    }
                                }
                                Spacer(modifier = Modifier.height(32.dp))

                                // BUTTONS
                                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                    MyButton("Go!", modifier=Modifier.testTag("goButtonPOI")) {
                                        navigationViewModel.destinationRoom = room
                                        navigationViewModel.startRoom = null
                                        navController.navigate("path")
                                    }
                                }

                                Spacer(modifier = Modifier.height(15.dp))


                                MyButton("Add as POI",modifier=Modifier.testTag("addPOIbutton")) {
                                    favorites.add(
                                        FavoritePOI(
                                            room.name,
                                            R.drawable.star_icon
                                        )
                                    )
                                    selectedRoomObject = null
                                    currentMode = "POI"
                                }
                            }
                        }
                    }

                    "HUB" -> {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Top
                        ) {
                            Text(
                                "What are you looking for?",
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF006B5F),
                                modifier = Modifier.padding(bottom = 40.dp, top = 20.dp)
                            )

                            // POI
                            Button(
                                onClick = { currentMode = "POI" },
                                modifier = Modifier.fillMaxWidth().height(65.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Start,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(28.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("Points of Interest", fontSize = 20.sp)
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Filtering by building and floor or by type of room
                            Button(
                                onClick = { currentMode = "BUILDING_OPTIONS" },
                                modifier = Modifier.fillMaxWidth().height(65.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Start,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon (painter = painterResource(id = R.drawable.build_icon), contentDescription = null, modifier = Modifier.size(28.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("Filter Rooms", fontSize = 20.sp)
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Settings
                            Button(
                                onClick = { currentMode = "SETTINGS" },
                                modifier = Modifier.fillMaxWidth().height(65.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006B5F)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Start,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.Default.Settings, contentDescription = null, modifier = Modifier.size(28.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("Settings", fontSize = 20.sp)
                                }
                            }
                        }
                    }

                    "SETTINGS" -> {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "User Settings",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF006B5F)
                            )

                            Spacer(modifier = Modifier.height(32.dp))

                            //e.g. accesibility
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Wheelchair Mode", fontSize = 20.sp)
                                Switch(
                                    checked = navigationViewModel.isWheelchairBound,
                                    onCheckedChange = { navigationViewModel.isWheelchairBound = it }, // Guarda en el ViewModel
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color(0xFF006B5F),
                                        uncheckedThumbColor = Color.Gray
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.height(30.dp))

                            Text(
                                text = "More settings coming soon...",
                                color = Color.Gray,
                                fontSize = 20.sp
                            )
                        }
                    }

                }
            }
        }
    }
}


@Composable
fun POIListItem(iconRes: Int, name: String,onClick: () -> Unit,modifier: Modifier = Modifier.testTag("poiItem_$name")) {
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

@Composable
fun NavigationScreen(
    navController: NavController,
    startRoom: Room,
    destinationRoom: Room,
    navigationViewModel: NavigationViewModel // Added param
) {
    val context = LocalContext.current

    val floorplanKeys = remember(startRoom, destinationRoom) {
        buildList {
            val startKey = floorplanKeyFromRoom(startRoom)
            add(startKey)

            val destKey = floorplanKeyFromRoom(destinationRoom)
            if (destKey != startKey) {
                add(destKey)
            }
        }
    }

    val bitmaps = remember(floorplanKeys) {
        floorplanKeys.mapNotNull { key ->
            val fileName = "${key.building}${key.floor}.pdf"
            loadPdfAsBitmap(context, fileName)
        }
    }

    var currentIndex by remember { mutableStateOf(0) }

    val startBuilding = startRoom.name.firstOrNull()
    val destBuilding = destinationRoom.name.firstOrNull()
    val sameBuilding = startBuilding != null && startBuilding == destBuilding

    // Build instructions
    val instructions = remember {
        PathInstructionBuilder.build(
            startRoom,
            destinationRoom,
            navigationViewModel.isWheelchairBound
        )
    }

    Scaffold(
        containerColor = Color(0xFFF8F8F8)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(30.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // BACK BUTTON
            Box(modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF006B5F),
                        contentColor = Color.White
                    ),
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Text("Back", fontSize = 20.sp)
                }
            }

            Text(
                text = "Navigation",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006B5F),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            // FLOORPLAN CARD
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                if (bitmaps.isNotEmpty()) {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            ZoomableImage(
                                bitmap = bitmaps[currentIndex],
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        if (bitmaps.size > 1) {
                            Button(
                                onClick = {
                                    currentIndex = (currentIndex + 1) % bitmaps.size
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF006B5F),
                                    contentColor = Color.White
                                )
                            ) {
                                Text("Next Floor")
                            }
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No floorplan found in assets.")
                    }
                }
            }

            // Footer with Instructions
            NavigationFooter(steps = instructions)
        }
    }
}



private data class FloorplanKey(val building: Char, val floor: Int)

private fun floorplanKeyFromRoom(room: Room): FloorplanKey {
    return FloorplanKey(room.building, room.floor)
}

@Composable
fun ZoomableImage(
    bitmap: Bitmap,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Box(modifier = modifier.clipToBounds()) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = "Floorplan",
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offset.x,
                    translationY = offset.y
                )
                .transformable(state = rememberTransformableState { zoomChange, panChange, _ ->
                    scale = (scale * zoomChange).coerceIn(1f, 5f) // Limit zoom between 1x and 5x
                    val extraWidth = (scale - 1) * 1000 // Approximate width
                    val extraHeight = (scale - 1) * 1000 // Approximate height

                    offset += panChange
                }),
            contentScale = ContentScale.Fit
        )

        if (scale > 1f || offset != Offset.Zero) {
            Button(
                onClick = {
                    // Reset to defaults
                    scale = 1f
                    offset = Offset.Zero
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006B5F).copy(alpha = 0.8f),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .align(Alignment.BottomEnd) // Position in bottom-right corner
                    .padding(16.dp),
                shape = CircleShape
            ) {
                Text("Reset")
            }
        }
    }
}

@Composable
fun NavigationFooter(
    steps: List<DirectionStep>,
    modifier: Modifier = Modifier
) {
    val chunks = remember(steps) { steps.chunked(3) }
    var index by remember { mutableStateOf(0) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(96.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // ◀ Previous
            IconButton(
                onClick = { if (index > 0) index-- },
                enabled = index > 0
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
            }

            // Icons
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                chunks.getOrNull(index)?.forEach { step ->
                    DirectionIconItem(step)
                }
            }

            // ▶ Next
            IconButton(
                onClick = { if (index < chunks.lastIndex) index++ },
                enabled = index < chunks.lastIndex
            ) {
                Icon(Icons.Default.ArrowForward, contentDescription = null)
            }
        }
    }
}


@Composable
fun DirectionIconItem(step: DirectionStep) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .size(72.dp)
            .border(
                width = 2.dp,
                color = Color(0xFF006B5F),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(8.dp)
    ) {
        Icon(
            imageVector = when (step.icon) {
                DirectionIcon.WALK -> Icons.Filled.DirectionsWalk
                DirectionIcon.TURN_LEFT -> Icons.Filled.TurnLeft
                DirectionIcon.TURN_RIGHT -> Icons.Filled.TurnRight
                DirectionIcon.ENTER_BUILDING -> Icons.Filled.Domain
                DirectionIcon.STAIRS -> Icons.Filled.Stairs
                DirectionIcon.ELEVATOR -> Icons.Filled.Elevator
                DirectionIcon.CORRIDOR -> Icons.Filled.Dehaze
                DirectionIcon.ARRIVAL -> Icons.Filled.Place
            },
            contentDescription = null,
            tint = Color(0xFF006B5F),
            modifier = Modifier.size(32.dp)
        )


        step.value?.let {
            Text(it.toString(), fontSize = 12.sp)
        }

        step.building?.let {
            Text(it.toString(), fontSize = 12.sp)
        }
    }
}
