package com.example.covidapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Hospital(
    val name: String,
    val url: String
)

class HospitalsActivity : ComponentActivity() {

    private val ukHospitals = listOf(
        Hospital(
            name = "Bolton NHS Foundation Trust / Royal Bolton Hospital",
            url = "https://www.boltonft.nhs.uk/"
        ),
        Hospital(
            name = "Manchester University NHS Foundation Trust",
            url = "https://mft.nhs.uk/coronavirus-covid-19/"
        ),
        Hospital(
            name = "Wythenshawe Hospital (respiratory services)",
            url = "https://mft.nhs.uk/wythenshawe/services/respiratory-and-allergy/covid-19/"
        ),
        Hospital(
            name = "Tameside Hospital",
            url = "https://www.tamesidehospital.nhs.uk/"
        ),
        Hospital(
            name = "Greater Manchester Mental Health (Long COVID services)",
            url = "https://www.gmmh.nhs.uk/post-covid-syndrome-service/"
        )
    )

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("UK Hospitals for COVID-19") },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    HospitalsScreen(
                        modifier = Modifier.padding(innerPadding),
                        hospitals = ukHospitals
                    )
                }
            }
        }
    }
}

@Composable
fun HospitalsScreen(modifier: Modifier = Modifier, hospitals: List<Hospital>) {
    LazyColumn(
        modifier = modifier.padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(hospitals) { hospital ->
            HospitalCard(hospital = hospital)
        }
    }
}

@Composable
fun HospitalCard(hospital: Hospital) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(hospital.url))
                context.startActivity(intent)
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Filled.LocalHospital,
                contentDescription = "Hospital",
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = hospital.name,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Filled.ChevronRight, contentDescription = "Open Link")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HospitalsScreenPreview() {
    val previewHospitals = listOf(
        Hospital("Bolton NHS Foundation Trust", "url"),
        Hospital("Manchester University NHS Foundation Trust", "url")
    )
    MaterialTheme {
        HospitalsScreen(hospitals = previewHospitals)
    }
}
