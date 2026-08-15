package tecmilenio.cancun.actividaduno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import tecmilenio.cancun.actividaduno.ui.theme.ActividadUnoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadUnoTheme {
                Principal()
            }
        }
    }
}

@Composable
fun Principal(){
    var mostrarRegistro by remember { mutableStateOf(value = false) }
    if (mostrarRegistro){
        pantallaRegistro(
            almostrarLogin = {
                mostrarRegistro = false
            }
        )
    } else {
        pantallaLogin(
            almostrarRegistro = {
                mostrarRegistro = true
            }
        )
    }
}

@Composable
fun pantallaLogin(almostrarRegistro: () -> Unit){
    var username by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de la app"
        )

        OutlinedTextField(
            value = username,
            label = { Text("usuario") },
            onValueChange = { textoNuevo ->
                username = textoNuevo
            }
        )
        OutlinedTextField(
            value = password,
            label = { Text("contraseña") },
            onValueChange = { textoNuevo ->
                password = textoNuevo
            },
            visualTransformation = PasswordVisualTransformation()
        )
        Button(
            onClick = { }
        ) {
            Text("Iniciar Sesión")
        }
        TextButton(
            onClick = almostrarRegistro
        ) {
            Text("¿No tienes una cuenta? Registrate")
        }
    }
}

@Composable
fun pantallaRegistro(almostrarLogin: () -> Unit){
    var name by remember { mutableStateOf(value = "") }
    var username by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de la app"
        )
        OutlinedTextField(
            value = name,
            label = { Text("Nombre Completo") },
            onValueChange = { textoNuevo ->
                name = textoNuevo
            }
        )

        OutlinedTextField(
            value = username,
            label = { Text("Usuario") },
            onValueChange = { textoNuevo ->
                username = textoNuevo
            }
        )
        OutlinedTextField(
            value = password,
            label = { Text("Contraseña") },
            onValueChange = { textoNuevo ->
                password = textoNuevo
            },
            visualTransformation = PasswordVisualTransformation()
        )
        Button(
            onClick = { }
        ) {
            Text("Registrarme")
        }
        TextButton(
            onClick = almostrarLogin
        ) {
            Text("¿Ya tienes una cuenta? Iniciar Sesión")
        }
    }
}