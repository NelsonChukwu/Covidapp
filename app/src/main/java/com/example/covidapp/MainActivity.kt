package com.example.covidapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// --- DATA CLASSES ---
data class CovidSummaryData(
    val newCases: String = "Loading...",
    val vaccinatedPercentage: String = "Loading...",
    val positivityRate: String = "Loading..."
)

data class UserData(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val photoUri: Uri? = null
)

data class DangerousHabit(
    val icon: ImageVector,
    val title: String,
    val description: String
)

data class CountryData(
    val name: String,
    val totalCases: String,
    val newCases: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedBottomNavItem by rememberSaveable { mutableStateOf("Home") }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("COVID-19 Dashboard", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    Icon(Icons.Filled.Coronavirus, contentDescription = "App Icon", modifier = Modifier.padding(start = 8.dp))
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                selectedItem = selectedBottomNavItem,
                onItemSelected = { selectedBottomNavItem = it }
            )
        },
        floatingActionButton = {
            if (selectedBottomNavItem == "Home") {
                ExtendedFloatingActionButton(
                    text = { Text("Contact Us") },
                    icon = { Icon(Icons.Filled.Email, contentDescription = "Contact Us") },
                    onClick = {
                        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:")
                            putExtra(Intent.EXTRA_EMAIL, arrayOf("nelsonokwudili@gmail.com"))
                            putExtra(Intent.EXTRA_SUBJECT, "Feedback for COVID-19 App")
                        }
                        context.startActivity(Intent.createChooser(emailIntent, "Send Feedback"))
                    }
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { innerPadding ->
        when (selectedBottomNavItem) {
            "Home" -> HomeScreen(Modifier.padding(innerPadding))
            "Statistics" -> StatisticsScreen(Modifier.padding(innerPadding))
            "Health" -> DangerousHabitsScreen(Modifier.padding(innerPadding))
            "Profile" -> ProfileScreen(Modifier.padding(innerPadding))
        }
    }
}

// --- HOME SCREEN & ITS COMPONENTS ---
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    var summaryData by remember { mutableStateOf(CovidSummaryData()) }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        delay(1500)
        summaryData = CovidSummaryData("2,583", "62.5%", "4.1%")
    }

    Column(
        modifier = modifier.padding(horizontal = 16.dp).verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        SearchBar(onSearch = { focusManager.clearFocus() })
        Spacer(modifier = Modifier.height(16.dp))
        SummarySection(data = summaryData)
        Spacer(modifier = Modifier.height(24.dp))
        ActionGrid()
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun SearchBar(onSearch: (String) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Search") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search Icon") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch(searchQuery) }),
        shape = RoundedCornerShape(28.dp)
    )
}

@Composable
fun SummarySection(data: CovidSummaryData) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("New cases: ${data.newCases} • Vaccinated: ${data.vaccinatedPercentage}", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(4.dp))
            Text("Positivity rate: ${data.positivityRate}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

data class ActionItem(val title: String, val icon: ImageVector, val onClick: () -> Unit)

@Composable
fun ActionGrid() {
    val context = LocalContext.current
    val actionItems = listOf(
        ActionItem("Check Symptoms", Icons.Filled.Science) { context.startActivity(Intent(context, SymptomsActivity::class.java)) },
        ActionItem("Live Statistics", Icons.Filled.BarChart) { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.worldometers.info/coronavirus/"))) },
        ActionItem("Vaccination Status", Icons.Filled.FactCheck) { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.nhs.uk/nhs-app/account/"))) },
        ActionItem("Find Hospitals", Icons.Filled.LocalHospital) { context.startActivity(Intent(context, HospitalsActivity::class.java)) },
        ActionItem("Latest News", Icons.Filled.Article) { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.who.int/news"))) },
        ActionItem("Emergency Help", Icons.Filled.SupportAgent) { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:119"))) }
    )

    Text("How can we help you?", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxWidth().heightIn(max = 400.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        gridItems(actionItems) { ActionCard(it) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionCard(item: ActionItem) {
    Card(onClick = item.onClick, modifier = Modifier.fillMaxWidth().aspectRatio(1.5f), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(item.icon, contentDescription = item.title, modifier = Modifier.size(36.dp))
            Spacer(Modifier.height(8.dp))
            Text(item.title, textAlign = TextAlign.Center, style = MaterialTheme.typography.labelLarge, lineHeight = 18.sp)
        }
    }
}

// --- BOTTOM NAVIGATION BAR ---
@Composable
fun BottomNavigationBar(selectedItem: String, onItemSelected: (String) -> Unit) {
    val items = listOf(
        "Home" to Icons.Filled.Home,
        "Statistics" to Icons.Filled.BarChart,
        "Health" to Icons.Filled.FavoriteBorder,
        "Profile" to Icons.Filled.Person
    )
    NavigationBar {
        items.forEach { (name, icon) ->
            NavigationBarItem(
                icon = { Icon(icon, contentDescription = name) },
                label = { Text(name) },
                selected = selectedItem == name,
                onClick = { onItemSelected(name) }
            )
        }
    }
}

// --- TAB SCREENS ---
@Composable
fun StatisticsScreen(modifier: Modifier = Modifier) {
    val countryData = listOf(
        CountryData("USA", "103.4M", "+5,261"),
        CountryData("India", "44.7M", "+2,109"),
        CountryData("France", "38.9M", "+3,587"),
        CountryData("Germany", "38.2M", "+11,040"),
        CountryData("Brazil", "37.1M", "+8,197"),
        CountryData("Japan", "33.3M", "+15,193"),
        CountryData("S. Korea", "30.8M", "+12,042"),
        CountryData("UK", "24.5M", "N/A"),
        CountryData("Russia", "22.8M", "+9,829"),
        CountryData("Turkey", "17.2M", "N/A")
    )

    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Global COVID-19 Cases",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
        item {
            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                Text("Country", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                Text("Total Cases", style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.End, modifier = Modifier.weight(1f))
                Text("New Cases", style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.End, modifier = Modifier.weight(0.8f))
            }
        }
        items(countryData) { country ->
            CountryCard(data = country)
        }
    }
}

@Composable
fun CountryCard(data: CountryData) {
    Card {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(data.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text(data.totalCases, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.End, modifier = Modifier.weight(1f))
            Text(data.newCases, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.End, modifier = Modifier.weight(0.8f))
        }
    }
}

@Composable
fun DangerousHabitsScreen(modifier: Modifier = Modifier) {
    val habits = listOf(
        DangerousHabit(Icons.Filled.SmokingRooms, "Smoking", "Weakens lung function and immune response."),
        DangerousHabit(Icons.Filled.Restaurant, "Unhealthy Diet", "High-sugar, processed foods can cause inflammation."),
        DangerousHabit(Icons.Filled.Bedtime, "Lack of Sleep", "Impairs the immune system's ability to fight infection."),
        DangerousHabit(Icons.Filled.Chair, "Sedentary Lifestyle", "Reduces circulation and can worsen underlying conditions."),
        DangerousHabit(Icons.Filled.LocalBar, "Excessive Alcohol", "Damages immune cells and hinders recovery."),
        DangerousHabit(Icons.Filled.Psychology, "High Stress", "Increases cortisol, which can suppress the immune system.")
    )

    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Habits That Can Increase COVID-19 Risk",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        items(habits) { habit ->
            HabitCard(habit = habit)
        }
    }
}

@Composable
fun HabitCard(habit: DangerousHabit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = habit.icon,
                    contentDescription = habit.title,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = habit.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(text = habit.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    var user by rememberSaveable { mutableStateOf<UserData?>(null) }
    var isEditing by rememberSaveable { mutableStateOf(user == null) }

    if (isEditing) {
        ProfileEditScreen(modifier, user, onSave = {
            user = it
            isEditing = false
        })
    } else {
        ProfileDisplayScreen(modifier, user!!, onEdit = { isEditing = true })
    }
}

@Composable
fun ProfileDisplayScreen(modifier: Modifier = Modifier, user: UserData, onEdit: () -> Unit) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Icon(Icons.Filled.Person, "User Photo", modifier = Modifier.size(120.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceVariant))

        Text(user.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Email: ${user.email}", style = MaterialTheme.typography.bodyLarge)
        Text("Phone: ${user.phone}", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.weight(1f))
        Button(onClick = onEdit) { Text("Edit Profile") }
    }
}

@Composable
fun ProfileEditScreen(modifier: Modifier = Modifier, initialUser: UserData?, onSave: (UserData) -> Unit) {
    var name by rememberSaveable { mutableStateOf(initialUser?.name ?: "") }
    var email by rememberSaveable { mutableStateOf(initialUser?.email ?: "") }
    var phone by rememberSaveable { mutableStateOf(initialUser?.phone ?: "") }

    Column(modifier = modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Your Profile", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 16.dp))

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email Address") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        
        OutlinedButton(onClick = { /* TODO: Implement Photo Picker */ }) { Text("Select Photo ID") }
        Spacer(Modifier.height(24.dp))
        
        Button(onClick = { onSave(UserData(name, email, phone)) }, modifier = Modifier.fillMaxWidth()) { Text("Save") }
    }
}

// --- PREVIEWS ---
@Preview(showBackground = true, name = "Health Screen Preview")
@Composable
fun DangerousHabitsScreenPreview() {
    MaterialTheme {
        DangerousHabitsScreen()
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun MainScreenPreview() {
    MaterialTheme {
        MainScreen()
    }
}
