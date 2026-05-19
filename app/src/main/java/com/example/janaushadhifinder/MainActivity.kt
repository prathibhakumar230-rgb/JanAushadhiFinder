package com.example.janaushadhifinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import java.util.Locale
import com.example.janaushadhifinder.ui.theme.TealPrimary





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainApp()
                }
            }
        }
    }
}

@Composable
fun MedicineCard(med: Medicine, onAddClick: () -> Unit) {
    val savings = med.brandedPrice - med.genericPrice
    val savingsPercent = if (med.brandedPrice > 0) ((savings / med.brandedPrice) * 100).toInt() else 0

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(med.brandName, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.weight(1f))

                Surface(
                    color = Color(0xFFE0F2F1),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Save ${savingsPercent}%",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Color(0xFF0D9488),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "Generic: ${med.genericName}",
                color = Color.Gray,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Branded: ₹${med.brandedPrice}", color = Color.Red, fontSize = 13.sp, style = TextStyle(textDecoration = TextDecoration.LineThrough))
                    Text("Jan Aushadhi: ₹${med.genericPrice}", color = Color(0xFF0D9488), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                Button(
                    onClick = onAddClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D9488)),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Text("Add +", fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun StoreLocatorScreen() {
    val storeLocations = listOf(
        LatLng(12.7108, 77.6974) to "Jan Aushadhi - Balaji Complex",
        LatLng(12.7056, 77.6925) to "Jan Aushadhi - Govt Hospital Anekal",
        LatLng(12.8444, 77.6631) to "Jan Aushadhi - E-City Phase 1",
        LatLng(12.8407, 77.6763) to "Jan Aushadhi - Veerasandra",
        LatLng(12.8250, 77.6750) to "Jan Aushadhi - Hebbagodi",
        LatLng(12.7250, 77.6850) to "Jan Aushadhi - Marsur Gate",
        LatLng(12.7800, 77.7000) to "Jan Aushadhi - Chandapura",
        LatLng(12.8000, 77.7100) to "Jan Aushadhi - Suryacity",
        LatLng(12.8150, 77.6550) to "Jan Aushadhi - Shikaripalya",
        LatLng(12.8550, 77.6450) to "Jan Aushadhi - Huskur Gate",
        LatLng(12.8650, 77.6250) to "Jan Aushadhi - Singasandra",
        LatLng(12.8900, 77.6100) to "Jan Aushadhi - Bommanahalli",
        LatLng(12.9100, 77.6300) to "Jan Aushadhi - HSR 2nd Sector",
        LatLng(12.9200, 77.6450) to "Jan Aushadhi - HSR 7th Sector",
        LatLng(12.9300, 77.6200) to "Jan Aushadhi - Koramangala 4th Block",
        LatLng(12.9050, 77.5900) to "Jan Aushadhi - Jayanagar 9th Block",
        LatLng(12.8950, 77.5850) to "Jan Aushadhi - JP Nagar 2nd Phase",
        LatLng(12.8800, 77.5750) to "Jan Aushadhi - Arekere",
        LatLng(12.8650, 77.5950) to "Jan Aushadhi - Begur Road",
        LatLng(12.8350, 77.6650) to "Jan Aushadhi - Electronic City Phase 2"
    )

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(12.8000, 77.6700), 11f)
    }

    val mapProperties = MapProperties(
        isMyLocationEnabled = false,
        mapType = MapType.NORMAL
    )
    val uiSettings = MapUiSettings(
        zoomControlsEnabled = true,
        myLocationButtonEnabled = false
    )

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = mapProperties,
            uiSettings = uiSettings
        ) {
            storeLocations.forEach { (location, title) ->
                Marker(
                    state = MarkerState(position = location),
                    title = title,
                    snippet = "Affordable Generic Medicine",
                    icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)
                )
            }
        }
    }
}

@Composable
fun SavingsCalculatorScreen(selectedMeds: List<Medicine>) {
    val totalBranded = selectedMeds.sumOf { it.brandedPrice }
    val totalGeneric = selectedMeds.sumOf { it.genericPrice }
    val totalSavings = totalBranded - totalGeneric

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Your Savings Tracker", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0D9488))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Total Monthly Savings", color = Color.White)
                Text("₹${String.format(Locale.US, "%.2f", totalSavings)}", fontSize = 40.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text("Yearly potential: ₹${String.format(Locale.US, "%.2f", totalSavings * 12)}", color = Color.White.copy(alpha = 0.8f))
            }
        }

        Text("Selected Medicines (${selectedMeds.size})", fontWeight = FontWeight.Bold)

        LazyColumn {
            items(selectedMeds) { med ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(med.brandName)
                    Text("Saved ₹${String.format(Locale.US, "%.2f", med.brandedPrice - med.genericPrice)}", color = Color(0xFF0D9488))
                }
                HorizontalDivider()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp() {
    val navController = rememberNavController()
    var searchQuery by remember { mutableStateOf("") }
    val selectedMeds = remember { mutableStateListOf<Medicine>() }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Jan Aushadhi", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("Healthcare Finder", fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = TealPrimary,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Medication, contentDescription = null) },
                    label = { Text("Search") },
                    selected = currentRoute == "search",
                    onClick = { navController.navigate("search") }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                    label = { Text("Locate") },
                    selected = currentRoute == "locate",
                    onClick = { navController.navigate("locate") }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.AccountBalanceWallet, contentDescription = null) },
                    label = { Text("Savings") },
                    selected = currentRoute == "savings",
                    onClick = { navController.navigate("savings") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "search",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "search") {
                HomeScreenContent(
                    searchQuery = searchQuery,
                    onQueryChange = { searchQuery = it },
                    medicines = allMedicines,
                    onAddMedicine = { selectedMeds.add(it) }
                )
            }
            composable("locate") { StoreLocatorScreen() }
            composable("savings") {
                SavingsCalculatorScreen(selectedMeds = selectedMeds)
            }
        }
    }
}

@Composable
fun HomeScreenContent(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    medicines: List<Medicine>,
    onAddMedicine: (Medicine) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0D9488)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Switch to Generic, Save up to 80%", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Enter any branded medicine name to find its Jan-Aushadhi equivalent.", color = Color.White.copy(alpha = 0.9f))
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange,
            placeholder = { Text("Search branded medicine (e.g. Pan 40)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (searchQuery.isNotEmpty()) {
            val filteredMeds = medicines.filter {
                it.brandName.contains(searchQuery, ignoreCase = true) ||
                        it.genericName.contains(searchQuery, ignoreCase = true)
            }

            filteredMeds.forEach { med ->
                MedicineCard(med = med, onAddClick = { onAddMedicine(med) })
            }
        } else {
            Text(
                "Start typing a medicine name to see its generic equivalent.",
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}
