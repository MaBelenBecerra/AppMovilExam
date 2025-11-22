package com.example.myapplication.ui.permissions

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.*

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PermissionsView() {
    val context = LocalContext.current

    val cameraPermissionState = rememberPermissionState(
        android.Manifest.permission.CAMERA
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        val statusText = when {
            cameraPermissionState.status.isGranted -> "Permiso Concedido: GRANTED"
            cameraPermissionState.status.shouldShowRationale -> "Necesitamos la cámara para tomar fotos."
            else -> "Permiso Denegado"
        }

        Text(text = statusText, modifier = Modifier.padding(16.dp))

        Button(onClick = {
            if (cameraPermissionState.status.shouldShowRationale) {
                cameraPermissionState.launchPermissionRequest()
            } else if (!cameraPermissionState.status.isGranted) {

                if (!cameraPermissionState.status.isGranted) {
                    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", context.packageName, null)
                    }
                    context.startActivity(intent)
                } else {
                    cameraPermissionState.launchPermissionRequest()
                }
            }
        }) {
            Text("Solicitar Permiso Cámara")
        }
    }
}