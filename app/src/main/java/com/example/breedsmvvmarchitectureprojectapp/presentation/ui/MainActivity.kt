package com.example.breedsmvvmarchitectureprojectapp.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.breedsmvvmarchitectureprojectapp.data.model.MessageApiJsonData
import com.example.breedsmvvmarchitectureprojectapp.presentation.viewmodel.MessageViewModel
import com.example.breedsmvvmarchitectureprojectapp.presentation.viewmodel.UiState
import com.example.breedsmvvmarchitectureprojectapp.ui.theme.BreedsMVVMArchitectureProjectAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BreedsMVVMArchitectureProjectAppTheme {
                val viewModel: MessageViewModel = viewModel()
                MessageScreen(viewModel)
                /**
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
                )
                }
                 */
            }
        }
    }
}

@Composable
fun MessageScreen(viewModel: MessageViewModel) {
    val state = viewModel.uiState.collectAsState()
    when (state.value) {
        is UiState.Loading -> LoadingScreen()
        is UiState.Error -> ErrorScreen(message = (state.value as UiState.Error).toString())
        is UiState.Success -> MainMessageList(messageApiJsonData = (state.value as UiState.Success).data)
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(message: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message)
    }
}

@Composable
fun MainMessageList(messageApiJsonData: MessageApiJsonData, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.padding(40.dp))
        Text(
            text = "MVVM Architecture",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = "List of Breeds",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(messageApiJsonData.message.keys.toList()) { breed ->
                val subBreeds = messageApiJsonData.message[breed]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), // Softer elevation
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = breed,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (subBreeds != null) {
                            if (subBreeds.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = subBreeds.joinToString(", "),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BreedsMVVMArchitectureProjectAppTheme {
        Greeting("Android")
    }
}