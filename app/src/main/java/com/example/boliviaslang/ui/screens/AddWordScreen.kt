package com.example.boliviaslang.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.boliviaslang.viewmodel.WordViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWordScreen(
    viewModel: WordViewModel,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var term by remember { mutableStateOf("") }
    var meaning by remember { mutableStateOf("") }
    var region by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var exampleSentence by remember { mutableStateOf("") }
    var exampleTranslation by remember { mutableStateOf("") }
    var funFact by remember { mutableStateOf("") }
    var showDuplicateError by remember { mutableStateOf(false) }

    val isValid = term.isNotBlank() && meaning.isNotBlank()
    val focusManager = LocalFocusManager.current
    val nextFieldActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add word") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Spacer(Modifier.height(8.dp))
            Text(
                "Fill in the details of the new word or expression. Only the term and meaning are required.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = term,
                onValueChange = {
                    term = it
                    showDuplicateError = false
                },
                label = { Text("Word or expression *") },
                placeholder = { Text("E.g. Chala") },
                singleLine = true,
                isError = showDuplicateError,
                supportingText = {
                    if (showDuplicateError) {
                        Text(
                            "This word already exists in the list.",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = meaning,
                onValueChange = { meaning = it },
                label = { Text("Meaning *") },
                placeholder = { Text("E.g. Sandal or flip-flop") },
                modifier = Modifier.fillMaxWidth().heightIn(min = 80.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Category (optional)") },
                placeholder = { Text("E.g. Food, Expression, Object...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = region,
                onValueChange = { region = it },
                label = { Text("Region (optional)") },
                placeholder = { Text("E.g. Santa Cruz, La Paz, nationwide...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = exampleSentence,
                onValueChange = { exampleSentence = it },
                label = { Text("Example sentence (optional)") },
                placeholder = { Text("E.g. Ponte tus chalas que hace calor") },
                modifier = Modifier.fillMaxWidth().heightIn(min = 70.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = exampleTranslation,
                onValueChange = { exampleTranslation = it },
                label = { Text("Example translation (optional)") },
                modifier = Modifier.fillMaxWidth().heightIn(min = 70.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = nextFieldActions
            )
            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = funFact,
                onValueChange = { funFact = it },
                label = { Text("Fun fact (optional)") },
                modifier = Modifier.fillMaxWidth().heightIn(min = 70.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() })
            )

            Spacer(Modifier.height(28.dp))

            Button(
                onClick = {
                    viewModel.addWord(
                        term = term,
                        meaning = meaning,
                        region = region,
                        category = category,
                        exampleSentence = exampleSentence,
                        exampleTranslation = exampleTranslation,
                        funFact = funFact,
                        onResult = { success ->
                            if (success) onSaved() else showDuplicateError = true
                        }
                    )
                },
                enabled = isValid,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Save word")
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}
