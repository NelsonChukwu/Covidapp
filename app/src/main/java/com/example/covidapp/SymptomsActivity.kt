package com.example.covidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class SymptomStage(
    val title: String,
    val description: String,
    val imageRes: Int // @DrawableRes
)

class SymptomsActivity : ComponentActivity() {

    private val symptomStages = listOf(
        SymptomStage(
            title = "Stage 1: Exposure & Incubation",
            description = "An abstract depiction of the virus replicating inside a seemingly healthy individual, with no outward signs of illness.",
            imageRes = R.drawable.stage1 // Corrected
        ),
        SymptomStage(
            title = "Stage 2: Early Symptoms / Mild Illness",
            description = "A person showing mild symptoms like a slight cough or feeling feverish, perhaps holding a tissue.",
            imageRes = R.drawable.stage2 // Corrected
        ),
        SymptomStage(
            title = "Stage 3: Moderate Illness",
            description = "A person experiencing more noticeable discomfort, possibly with a worried expression, indicating more pronounced respiratory issues.",
            imageRes = R.drawable.stage3 // Corrected
        ),
        SymptomStage(
            title = "Stage 4: Severe Illness",
            description = "A patient in a hospital bed, perhaps with medical equipment like an oxygen mask or IV, signifying critical care.",
            imageRes = R.drawable.stage4 // Corrected
        ),
        SymptomStage(
            title = "Stage 5: Recovery",
            description = "A person slowly regaining strength, perhaps doing light activities or looking reflective, indicating the long process of healing and potential lingering symptoms.",
            imageRes = R.drawable.stage5 // Corrected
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
                            title = { Text("COVID-19 Stages") },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    SymptomsScreen(
                        modifier = Modifier.padding(innerPadding),
                        stages = symptomStages
                    )
                }
            }
        }
    }
}

@Composable
fun SymptomsScreen(modifier: Modifier = Modifier, stages: List<SymptomStage>) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(stages) { stage ->
            SymptomStageCard(stage = stage)
        }
    }
}

@Composable
fun SymptomStageCard(stage: SymptomStage) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = stage.imageRes),
                contentDescription = stage.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = stage.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stage.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SymptomsScreenPreview() {
    val previewStages = listOf(
        SymptomStage("Stage 1: Incubation", "Description for stage 1...", 0),
        SymptomStage("Stage 2: Mild", "Description for stage 2...", 0)
    )
    MaterialTheme {
        // This is a simplified preview. For a real preview to work,
        // you would need sample drawable resources in your preview configuration.
        SymptomsScreen(stages = previewStages)
    }
}
