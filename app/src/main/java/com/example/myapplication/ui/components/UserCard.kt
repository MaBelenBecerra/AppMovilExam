package com.example.myapplication.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp

@Composable
fun UserCard(
    nombre: String,
    fotoUrl: String,
    onFollowClick: () -> Unit
) {

    var isFollowing by remember { mutableStateOf(false) }

    Card(
        elevation = 4.dp,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                Image(
                    painter = rememberVectorPainter(Icons.Default.Person),
                    contentDescription = "Foto de usuario",
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(text = nombre, style = MaterialTheme.typography.h6)
                    Text(
                        text = if (isFollowing) "Estado: Siguiendo" else "Estado: No siguiendo",
                        style = MaterialTheme.typography.caption
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))


            Button(
                onClick = {
                    isFollowing = !isFollowing
                    onFollowClick()
                },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = if (isFollowing) MaterialTheme.colors.secondary else MaterialTheme.colors.primary
                )
            ) {
                Text(text = if (isFollowing) "Dejar de Seguir" else "Seguir")
            }
        }
    }
}