package com.example.muebleskolossos

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*

@Composable
fun LoginScreen(onToRegister: () -> Unit, onToForgot: () -> Unit, onToHome: (String, String, Boolean) -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Column(Modifier.padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.login_title), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(20.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text(stringResource(R.string.login_email)) }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White))
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text(stringResource(R.string.login_password)) }, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation(), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White))
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it }, colors = CheckboxDefaults.colors(uncheckedColor = Color.White))
                Text(stringResource(R.string.login_remember), color = Color.White, fontSize = 14.sp)
            }
            ButtonMorado(stringResource(R.string.login_title)) { onToHome(email, password, rememberMe) }
            TextButton(onClick = onToForgot) { Text(stringResource(R.string.login_forgot_pass), color = Color.White) }
            TextButton(onClick = onToRegister) { Text(stringResource(R.string.login_no_account), color = Color.White) }
        }
    }
}

@Composable
fun RegistroScreen(onToAddress: () -> Unit, onToLogin: () -> Unit) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var p1 by rememberSaveable { mutableStateOf("") }
    var p2 by rememberSaveable { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Column(Modifier.padding(horizontal = 30.dp)) {
            Text(stringResource(R.string.register_title), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            RegistroTextField(nombre, { nombre = it }, stringResource(R.string.register_name_hint), Icons.Default.Person)
            RegistroTextField(correo, { correo = it }, stringResource(R.string.register_email_hint), Icons.Default.Email)
            RegistroTextField(p1, { p1 = it }, stringResource(R.string.register_pass_hint), Icons.Default.Lock, isPassword = true)
            RegistroTextField(p2, { p2 = it }, stringResource(R.string.register_confirm_hint), Icons.Default.Lock, isPassword = true)
            Spacer(Modifier.height(20.dp))
            ButtonMorado(stringResource(R.string.register_next)) { onToAddress() }
            TextButton(onClick = onToLogin, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.register_already_account), color = Color.White, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) }
        }
    }
}

@Composable
fun RecuperarPassScreen(onBack: () -> Unit, onToVerify: () -> Unit) {
    var correo by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Column(Modifier.padding(25.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Email, null, tint = Color(0xFFF1C40F))
                Text(stringResource(R.string.recover_pass_title), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            Card(Modifier.padding(top = 15.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(15.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text(stringResource(R.string.recover_instruction), color = Color.Black)
                    OutlinedTextField(value = correo, onValueChange = { correo = it }, placeholder = { Text(stringResource(R.string.recover_email_placeholder)) }, modifier = Modifier.fillMaxWidth().padding(vertical = 15.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color(0xFFE8DAEF)))
                    ButtonMorado(stringResource(R.string.recover_btn_send)) { onToVerify() }
                    TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.profile_btn_back), color = Color.Black, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }
                }
            }
        }
    }
}

@Composable
fun VerificarCodigoScreen(onBack: () -> Unit, onNext: () -> Unit) {
    var codigo by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Card(Modifier.padding(25.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(15.dp)) {
            Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(stringResource(R.string.recover_verify_title), fontWeight = FontWeight.Bold, color = Color.Black)
                OutlinedTextField(value = codigo, onValueChange = { if(it.length <= 6) codigo = it }, modifier = Modifier.padding(vertical = 20.dp), textStyle = androidx.compose.ui.text.TextStyle(textAlign = TextAlign.Center, fontSize = 24.sp))
                ButtonMorado(stringResource(R.string.recover_verify_btn)) { onNext() }
            }
        }
    }
}

@Composable
fun RestablecerPasswordScreen(onBack: () -> Unit) {
    var p1 by rememberSaveable { mutableStateOf("") }
    var p2 by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Card(Modifier.padding(25.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(15.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text(stringResource(R.string.recover_new_pass), fontWeight = FontWeight.Bold, color = Color.Black)
                OutlinedTextField(value = p1, onValueChange = { p1 = it }, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation())
                Text(stringResource(R.string.recover_confirm_new_pass), Modifier.padding(top = 10.dp), fontWeight = FontWeight.Bold, color = Color.Black)
                OutlinedTextField(value = p2, onValueChange = { p2 = it }, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation())
                Spacer(Modifier.height(20.dp))
                ButtonMorado(stringResource(R.string.recover_reset_btn)) { onBack() }
            }
        }
    }
}