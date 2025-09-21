package com.example.registration

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun RegistrationScreen(
    nim: String,
    nama: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var nimInput by remember { mutableStateOf("") }
    var namaInput by remember { mutableStateOf("") }
    var emailInput by remember { mutableStateOf("") }
    var tglLahirInput by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "NIM: $nim", fontSize = 18.sp)
        Text(text = "Nama: $nama", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nimInput,
            onValueChange = { nimInput = it },
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = namaInput,
            onValueChange = { namaInput = it },
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        OutlinedTextField(
            value = tglLahirInput,
            onValueChange = { tglLahirInput = it },
            label = { Text("Tanggal Lahir (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "Registrasi berhasil: $namaInput",
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPreview() {
    RegistrationScreen(nim = "235150401111015", nama = "Jovita Dhea")
}
