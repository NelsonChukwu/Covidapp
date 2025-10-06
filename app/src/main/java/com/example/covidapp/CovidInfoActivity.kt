package com.example.covidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
// Ensure CovidInfoAdapter is in this package or import it correctly if it's elsewhere.
// import com.example.covidapp.CovidInfoAdapter

class CovidInfoActivity : ComponentActivity() {
    // As in the original Java code, the adapter is instantiated here.
    // For more complex scenarios, consider using a ViewModel.
    private val adapter = CovidInfoAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // It's good practice to have a top-level theme for your app.
            // If you have a Theme.kt (e.g., in a ui.theme package like ui.theme.CovidappTheme),
            // you should use it here instead of the default MaterialTheme.
            // For example: YourAppTheme { CovidInfoScreen(...) }
            MaterialTheme {
                CovidInfoScreen(
                    causes = adapter.getCauses(),
                    preventionMethods = adapter.getPreventionMethods(),
                    treatments = adapter.getTreatments()
                )
            }
        }
    }
}

@Composable
fun CovidInfoScreen(
    causes: List<String>,
    preventionMethods: List<String>,
    treatments: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Make the column scrollable
            .padding(16.dp)
    ) {
        InfoCard(
            label = stringResource(R.string.covid_info_causes_label),
            items = causes
        )
        Spacer(modifier = Modifier.height(16.dp)) // Space between cards
        InfoCard(
            label = stringResource(R.string.covid_info_prevention_label),
            items = preventionMethods
        )
        Spacer(modifier = Modifier.height(16.dp))
        InfoCard(
            label = stringResource(R.string.covid_info_treatment_label),
            items = treatments
        )
    }
}

@Composable
fun InfoCard(label: String, items: List<String>, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // Adds a subtle shadow
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleLarge, // Using Material 3 typography
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            items.forEach { item ->
                Text(
                    text = "• $item", // Bullet point for each item
                    style = MaterialTheme.typography.bodyLarge, // Using Material 3 typography
                    modifier = Modifier.padding(start = 8.dp, top = 4.dp, bottom = 4.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CovidInfoScreenPreview() {
    MaterialTheme { // For preview, using default MaterialTheme.
        CovidInfoScreen(
            causes = listOf(
                "Exposure to respiratory droplets from an infected person.",
                "Touching contaminated surfaces then touching face."
            ),
            preventionMethods = listOf(
                "Wear a well-fitting mask.",
                "Practice social distancing.",
                "Wash hands frequently with soap and water.",
                "Get vaccinated and stay up-to-date with boosters."
            ),
            treatments = listOf(
                "Rest and stay hydrated.",
                "Use over-the-counter medicines for symptom relief.",
                "Consult a doctor if symptoms worsen or if you have underlying health conditions."
            )
        )
    }
}