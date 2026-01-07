package com.ariandev.pedregalmap.ui.form

import android.Manifest
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ariandev.pedregalmap.R
import com.ariandev.pedregalmap.ui.data.RetrofitClient
import com.ariandev.pedregalmap.ui.theme.SplashGradient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.SocketTimeoutException


@Composable
fun FormScreen(navController: NavController) {
    var loading by remember { mutableStateOf(false) }


    val categorias = listOf(
        Option("Accidentes", "A"),
        Option("Vialidad", "V"),
        Option("Urbanidad", "U")
    )

    val severities = listOf(
        Option("Baja", "B"),
        Option("Media", "M"),
        Option("Alta", "A")
    )

    val statuses = listOf(
        Option("Abierto", "A"),
        Option("En proceso", "E"),
        Option("Cerrado", "C")
    )

    var categoria by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    var latitude by remember { mutableStateOf("") }
    var longitude by remember { mutableStateOf("") }

    var submitted by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { granted ->
            if (granted[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
                getLastKnownLocation(context) { lat, lon ->
                    latitude = lat
                    longitude = lon
                }
            }
        }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    val isFormValid =
        categoria.isNotBlank() &&
                severity.isNotBlank() &&
                status.isNotBlank() &&
                titulo.isNotBlank() &&
                descripcion.isNotBlank() &&
                latitude.isNotBlank() &&
                longitude.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF7FA))
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(SplashGradient),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.ic_home),
                contentDescription = null,
                modifier = Modifier.size(656.dp)
            )
        }

        Column(modifier = Modifier.padding(20.dp)) {

            DropdownField("Categoría", categoria, categorias) { categoria = it }
            ErrorText(categoria, submitted)
            Spacer(modifier = Modifier.Companion.height(16.dp))
            DropdownField("Severity", severity, severities) { severity = it }
            ErrorText(severity, submitted)
            Spacer(modifier = Modifier.Companion.height(16.dp))
            DropdownField("Status", status, statuses) { status = it }
            ErrorText(status, submitted)
            Spacer(modifier = Modifier.Companion.height(16.dp))
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth(),
                isError = submitted && titulo.isBlank()
            )
            ErrorText(titulo, submitted)
            Spacer(modifier = Modifier.Companion.height(16.dp))
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp),
                minLines = 4,
                maxLines = 6,
                isError = submitted && descripcion.isBlank()
            )

            ErrorText(descripcion, submitted)
            Spacer(modifier = Modifier.Companion.height(16.dp))
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {


                    submitted = true
                    if (isFormValid && !loading) {
                        loading = true
                        scope.launch {
                            try {
                                val response = withContext(Dispatchers.IO) {
                                    RetrofitClient.api.createIncident(
                                        IncidentRequest(
                                            category = categoria,
                                            severity = severity,
                                            status = status,
                                            title = titulo,
                                            description = descripcion,
                                            latitude = latitude,
                                            longitude = longitude
                                        )
                                    )
                                }

                                if (response.isSuccessful) {
                                    Toast
                                        .makeText(context, "Incidente creado correctamente", Toast.LENGTH_SHORT)
                                        .show()

                                    navController.navigate("success")
                                } else {
                                    Toast
                                        .makeText(
                                            context,
                                            "Error del servidor (${response.code()})",
                                            Toast.LENGTH_LONG
                                        )
                                        .show()
                                }

                            } catch (e: SocketTimeoutException) {
                                Toast
                                    .makeText(
                                        context,
                                        "El servidor tardó demasiado en responder. Intenta de nuevo.",
                                        Toast.LENGTH_LONG
                                    )
                                    .show()

                            } catch (e: Exception) {
                                Toast
                                    .makeText(
                                        context,
                                        "Error inesperado: ${e.localizedMessage}",
                                        Toast.LENGTH_LONG
                                    )
                                    .show()

                            } finally {
                                loading = false
                            }
                        }

                    }
                },
                enabled = !loading,
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6A9FA5)
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Crear")
                }
            }
        }
    }
}

@Composable
fun ErrorText(value: String, submitted: Boolean) {
    if (submitted && value.isBlank()) {
        Text(
            text = "Campo obligatorio",
            color = Color.Red,
            fontSize = 12.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    value: String,
    options: List<Option>,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val text = options.find { it.value == value }?.label ?: ""

    ExposedDropdownMenuBox(expanded, { expanded = !expanded }) {
        OutlinedTextField(
            value = text,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
            }
        )

        ExposedDropdownMenu(expanded, { expanded = false }) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it.label) },
                    onClick = {
                        onChange(it.value)
                        expanded = false
                    }
                )
            }
        }
    }
}
