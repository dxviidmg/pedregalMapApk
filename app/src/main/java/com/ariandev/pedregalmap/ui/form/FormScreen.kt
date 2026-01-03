package com.ariandev.pedregalmap.ui.form

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ariandev.pedregalmap.R
import com.ariandev.pedregalmap.ui.theme.SplashGradient
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
fun FormHeader() {
    Box(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .height(220.dp)
            .background(SplashGradient),
        contentAlignment = Alignment.Companion.Center
    ) {
        Column(horizontalAlignment = Alignment.Companion.CenterHorizontally) {

            Image(
                painter = painterResource(R.drawable.ic_home),
                contentDescription = "Logo",
                modifier = Modifier.Companion.size(56.dp)
            )


        }
    }
}


@Composable
fun FormScreen(navController: NavController) {

    Column(modifier = Modifier.Companion.fillMaxSize()) {

        FormHeader()

        FormBody(
            onSubmit = {
                navController.navigate("success")
            }
        )
    }
}

@Composable
fun FormBody(onSubmit: () -> Unit) {

    var categoria by remember { mutableStateOf("") }
    var gravedad by remember { mutableStateOf("") }
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.Companion
            .fillMaxSize()
            .background(Color(0xFFFDF7FA))
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Ingrese los datos de la incidencia",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.Companion.height(16.dp))

        DropdownField(
            label = "Categoria",
            value = categoria,
            options = listOf("Alta", "Media", "Baja"),
            onValueChange = { categoria = it }
        )

        ErrorText(categoria)

        DropdownField(
            label = "Gravedad",
            value = gravedad,
            options = listOf("seguridad", "accidentes"),
            onValueChange = { gravedad = it }
        )

        ErrorText(gravedad)

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Titulo") },
            modifier = Modifier.Companion.fillMaxWidth()
        )

        ErrorText(titulo)

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier.Companion
                .fillMaxWidth()
                .height(120.dp)
        )

        ErrorText(descripcion)

        Spacer(modifier = Modifier.Companion.height(24.dp))

        Button(
            onClick = onSubmit,
            modifier = Modifier.Companion
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6A9FA5)
            )
        ) {
            Text("Crear")
        }
    }
}

@Composable
fun ErrorText(value: String) {
    if (value.isBlank()) {
        Text(
            text = "Seleccione una opción",
            color = Color.Companion.Red,
            fontSize = 12.sp,
            modifier = Modifier.Companion.padding(bottom = 8.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    value: String,
    options: List<String>,
    onValueChange: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {

        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
            },
            modifier = Modifier.Companion
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onValueChange(it)
                        expanded = false
                    }
                )
            }
        }
    }
}