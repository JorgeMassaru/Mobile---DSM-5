package com.fatec.ktor.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fatec.ktor.ui.components.DddItem

@Composable
fun DddScreen(
    viewModel: DddViewModel,
    modifier: Modifier = Modifier
) {
    var ddd by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf<String?>(null) }
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = ddd,
            onValueChange = { newValue ->
                if (newValue.length <= 2 && newValue.all { it.isDigit() }) {
                    ddd = newValue
                    localError = null
                }
            },
            label = {
                Text("Digite o ddd (1 - 99)")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            isError = localError != null
        )

        localError?.let { messageString ->
            Text(
                text = messageString,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val dddInt = ddd.toIntOrNull()
                if(dddInt == null || dddInt < 1|| dddInt >99){
                    localError = "Digite um ano válido entre 1 - 99"

                }else{
                    localError = null
                    viewModel.getDdd(ddd)
                }
            }
        ) {
            Text("Buscar DDD's")
        }
        Spacer(modifier = Modifier.height(8.dp))

        when(val state = uiState){
            is DddScreenState.Idle->{}
            is DddScreenState.Loading->{
                CircularProgressIndicator()
            }
            is DddScreenState.Success->{
                LazyColumn {
                    items (state.ddds) { ddd ->
                        DddItem(ddd = ddd)
                    }
                }
            }
            is DddScreenState.Error->{
                Text(text = state.message, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}