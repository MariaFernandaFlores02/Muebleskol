package com.example.muebleskolossos

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*

@Composable
fun HeaderLogo() {
    Box(Modifier.fillMaxWidth().height(220.dp).background(Color(0xFFCBB6D9)), contentAlignment = Alignment.Center) {
        Image(painter = painterResource(id = R.drawable.kolossos), contentDescription = null, modifier = Modifier.size(180.dp))
    }
}

@Composable
fun ButtonMorado(texto: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(55.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8E67AB)), shape = RoundedCornerShape(10.dp)) {
        Text(text = texto, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
fun RegistroTextField(value: String, onValueChange: (String) -> Unit, label: String, icon: ImageVector, modifier: Modifier = Modifier, isPassword: Boolean = false, keyboardOptions: KeyboardOptions = KeyboardOptions.Default) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        placeholder = { Text(label, color = Color.Gray) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = Color.Gray) },
        modifier = modifier.fillMaxWidth().padding(vertical = 6.dp),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = keyboardOptions,
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White, unfocusedTextColor = Color.Black, focusedTextColor = Color.Black, unfocusedBorderColor = Color.Gray)
    )
}

@Composable
fun PaymentDataField(value: String, onValueChange: (String) -> Unit, label: String, icon: ImageVector?, modifier: Modifier = Modifier, isPassword: Boolean = false) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        placeholder = { Text(label, color = Color.Gray, fontSize = 14.sp) },
        leadingIcon = if (icon != null) { { Icon(icon, contentDescription = null, tint = Color.Gray) } } else null,
        modifier = modifier.height(60.dp),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(0.dp),
        colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White, unfocusedTextColor = Color.Black, focusedTextColor = Color.Black, unfocusedBorderColor = Color.Transparent),
        singleLine = true
    )
}

@Composable
fun DireccionPagoScreen(onFinish: () -> Unit) {
    var dir by rememberSaveable { mutableStateOf("") }
    var city by rememberSaveable { mutableStateOf("") }
    var cp by rememberSaveable { mutableStateOf("") }
    var cardNumber by rememberSaveable { mutableStateOf("") }
    var expiryDate by rememberSaveable { mutableStateOf("") }
    var cvv by rememberSaveable { mutableStateOf("") }
    var saveCard by rememberSaveable { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(Color(0xFF221F1F)).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
        HeaderLogo()
        Column(Modifier.padding(horizontal = 25.dp, vertical = 20.dp)) {
            Text(text = stringResource(R.string.address_title), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))
            RegistroTextField(dir, { dir = it }, stringResource(R.string.address_hint), Icons.Default.LocationOn)
            RegistroTextField(city, { city = it }, stringResource(R.string.city_hint), Icons.Default.Home)
            RegistroTextField(cp, { if (it.length <= 5) cp = it }, stringResource(R.string.zip_hint), Icons.Default.Info, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))

            Spacer(Modifier.height(20.dp))
            Text(text = stringResource(R.string.payment_info_title), color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(4.dp), border = BorderStroke(1.dp, Color.Gray), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
                    RegistroTextField(value = cardNumber, onValueChange = { if (it.length <= 16) cardNumber = it }, label = stringResource(R.string.card_number_hint), icon = Icons.Default.ShoppingCart, modifier = Modifier.weight(1.5f), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    VerticalDivider(color = Color.Gray, modifier = Modifier.fillMaxHeight().padding(vertical = 8.dp))
                    PaymentDataField(value = expiryDate, onValueChange = { if (it.length <= 4) expiryDate = it }, label = stringResource(R.string.card_expiry_hint), icon = null, modifier = Modifier.weight(0.8f))
                    VerticalDivider(color = Color.Gray, modifier = Modifier.fillMaxHeight().padding(vertical = 8.dp))
                    PaymentDataField(value = cvv, onValueChange = { if (it.length <= 3) cvv = it }, label = stringResource(R.string.card_cvv_hint), icon = Icons.Outlined.Lock, modifier = Modifier.weight(0.8f), isPassword = true)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 15.dp).clickable { saveCard = !saveCard }) {
                Checkbox(checked = saveCard, onCheckedChange = { saveCard = it }, colors = CheckboxDefaults.colors(checkedColor = Color(0xFFE67E22), uncheckedColor = Color.White))
                Text(stringResource(R.string.card_save_label), color = Color.White, fontSize = 16.sp)
            }

            ButtonMorado(stringResource(R.string.btn_create_account)) { onFinish() }
            Text(text = stringResource(R.string.add_other_payment), color = Color.White, fontSize = 14.sp, modifier = Modifier.fillMaxWidth().padding(top = 15.dp), textAlign = TextAlign.Center)
            Spacer(Modifier.height(40.dp))
        }
    }
}