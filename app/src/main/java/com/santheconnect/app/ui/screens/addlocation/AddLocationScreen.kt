package com.santheconnect.app.ui.screens.addlocation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.santheconnect.app.utils.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddLocationScreen(
    onNavigateBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: AddLocationViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(Constants.CATEGORIES[0]) }
    
    val uiState by viewModel.uiState.collectAsState()
    val suggestedTags by viewModel.suggestedTags.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AddLocationUiState.Success) {
            onSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Location") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            
            Button(onClick = { viewModel.generateTags(description) }) {
                Text("Generate Tags with AI")
            }
            
            if (suggestedTags.isNotEmpty()) {
                Text("Suggested Tags: ${suggestedTags.joinToString(", ")}")
            }

            OutlinedTextField(
                value = village,
                onValueChange = { village = it },
                label = { Text("Village") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = district,
                onValueChange = { district = it },
                label = { Text("District") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.submitLocation(
                        name = name,
                        description = description,
                        category = selectedCategory,
                        village = village,
                        district = district,
                        timing = "9 AM - 6 PM", // placeholder
                        santheDays = emptyList(), // placeholder
                        tags = suggestedTags,
                        imageUri = null // placeholder
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState !is AddLocationUiState.Loading && name.isNotBlank()
            ) {
                if (uiState is AddLocationUiState.Loading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("Submit")
                }
            }
        }
    }
}
