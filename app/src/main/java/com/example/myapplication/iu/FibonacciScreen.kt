package com.example.myapplication.iu

// --- IMPORTANTE: COPIA DESDE AQUÍ ---
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState // Soluciona error de collectAsState
import androidx.compose.runtime.getValue       // Soluciona error de getValue
import androidx.compose.ui.Alignment         // Soluciona error de Alignment
import androidx.compose.ui.Modifier          // Soluciona error de Modifier
import androidx.compose.ui.unit.dp           // Soluciona error de dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.viewModel.FibonacciViewModel

@Composable
fun FibonacciScreen(
    viewModel: FibonacciViewModel = viewModel()
) {
    // state recoge el flujo del ViewModel
    val fibList by viewModel.fibList.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Fibonacci Generator",
            style = MaterialTheme.typography.h4,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.generateNext() }) {
                Text("Siguiente")
            }

            OutlinedButton(onClick = { viewModel.reset() }) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(fibList) { number ->
                Card(
                    elevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = number.toString(),
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.h6
                    )
                }
            }
        }
    }
}