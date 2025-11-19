package cl.inacap.colocolo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import cl.inacap.colocolo.nav.Route

@Composable
fun RegisterContent(
    name: String,
    lastname: String,
    number: String,
    email: String,
    pwd: String,
    onNameChange: (String) -> Unit,
    onLastnameChange: (String) -> Unit,
    onNumberChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPwdChange: (String) -> Unit,
    onRegisterClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Crear cuenta",
            fontSize = 22.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = lastname,
            onValueChange = onLastnameChange,
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = number,
            onValueChange = onNumberChange,
            label = { Text("Número") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = pwd,
            onValueChange = onPwdChange,
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onRegisterClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear cuenta")
        }
    }
}

@Composable
fun RegisterScreen(nav: NavController) {
    var name by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pwd by remember { mutableStateOf("") }

    RegisterContent(
        name = name,
        lastname = lastname,
        number = number,
        email = email,
        pwd = pwd,
        onNameChange = { name = it },
        onLastnameChange = { lastname = it },
        onNumberChange = { number = it },
        onEmailChange = { email = it },
        onPwdChange = { pwd = it },
        onRegisterClick = { nav.navigate(Route.Login.path) }
    )
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    RegisterContent(
        name = "Nicolás",
        lastname = "Colo",
        number = "12345678",
        email = "test@correo.com",
        pwd = "1234",
        onNameChange = {},
        onLastnameChange = {},
        onNumberChange = {},
        onEmailChange = {},
        onPwdChange = {},
        onRegisterClick = {}
    )
}
