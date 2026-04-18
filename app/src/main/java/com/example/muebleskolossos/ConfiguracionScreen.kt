package com.example.muebleskolossos

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

@Composable
fun ConfiguracionScreen(
    onBack: () -> Unit,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    currentLanguageCode: String,
    onLanguageChange: (String) -> Unit,
    isNotificationsEnabled: Boolean,
    onNotificationsChange: (Boolean) -> Unit
) {
    // ==========================================
    // 1. SECCIÓN DE LÓGICA Y ESTADOS
    // ==========================================
    val context = LocalContext.current
    val phoneNumber = "+528134114386"
    val whatsappMsg = stringResource(R.string.whatsapp_message)

    // Estados para controlar la visibilidad de los diálogos
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showContactDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // ==========================================
    // 2. ESTRUCTURA PRINCIPAL DE LA UI
    // ==========================================
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // --- HEADER (Logo y Botón Volver) ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (isDarkMode) Color(0xFF2C2C2C) else Color(0xFFE0E0E0))
                .padding(top = 40.dp, bottom = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.kolossos),
                contentDescription = null,
                modifier = Modifier.size(100.dp).clip(CircleShape)
            )
            Box(Modifier.fillMaxWidth().padding(end = 16.dp), contentAlignment = Alignment.TopEnd) {
                Button(
                    onClick = onBack,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Text(stringResource(R.string.profile_btn_back))
                }
            }
        }

        // --- TÍTULO ---
        Text(
            text = stringResource(R.string.menu_settings),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(20.dp)
        )

        // ==========================================
        // 3. LISTA DE OPCIONES (BOTONES)
        // ==========================================
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Notificaciones
            ItemConfig(
                icon = Icons.Outlined.Notifications,
                title = stringResource(R.string.config_notifications),
                isSwitch = true,
                switchChecked = isNotificationsEnabled,
                onSwitchChange = onNotificationsChange
            )

            // Modo Oscuro
            ItemConfig(
                icon = Icons.Outlined.DarkMode,
                title = stringResource(R.string.config_dark_mode),
                isSwitch = true,
                switchChecked = isDarkMode,
                onSwitchChange = onDarkModeChange
            )

            // Idioma
            ItemConfig(
                icon = Icons.Outlined.Translate,
                title = stringResource(R.string.config_language),
                onClick = { showLanguageDialog = true }
            )

            // Ayuda
            ItemConfig(
                icon = Icons.Outlined.HelpOutline,
                title = stringResource(R.string.config_help),
                onClick = { showHelpDialog = true }
            )

            // Privacidad
            ItemConfig(
                icon = Icons.Outlined.Lock,
                title = stringResource(R.string.config_privacy_policy),
                onClick = { showPrivacyDialog = true }
            )

            // Términos
            ItemConfig(
                icon = Icons.Outlined.Description,
                title = stringResource(R.string.config_terms_conditions),
                onClick = { showTermsDialog = true }
            )

            // Contacto (Directo a WhatsApp/Llamada)
            ItemConfig(
                icon = Icons.Outlined.Email,
                title = stringResource(R.string.config_contact_us),
                onClick = { showContactDialog = true }
            )

            // Compartir App (Selector de Android)
            ItemConfig(
                icon = Icons.Outlined.Share,
                title = stringResource(R.string.config_share_app),
                onClick = {
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_message))
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, context.getString(R.string.share_title))
                    context.startActivity(shareIntent)
                }
            )

            // Eliminar Cuenta
            ItemConfig(
                icon = Icons.Outlined.Delete,
                title = stringResource(R.string.config_delete_account),
                onClick = { showDeleteDialog = true }
            )

            Spacer(modifier = Modifier.height(30.dp))
        }
    }

    // ==========================================
    // 4. SECCIÓN DE DIÁLOGOS
    // ==========================================

    if (showLanguageDialog) {
        LanguageSelectionDialog(currentLanguageCode, { showLanguageDialog = false }, onLanguageChange)
    }

    // Ayuda
    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text(stringResource(R.string.help_title), fontWeight = FontWeight.Bold) },
            text = { Text(stringResource(R.string.help_instructions)) },
            confirmButton = { TextButton(onClick = { showHelpDialog = false }) { Text(stringResource(R.string.btn_close)) } }
        )
    }

    // Privacidad con Scroll
    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text(stringResource(R.string.privacy_title), fontWeight = FontWeight.Bold) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(stringResource(R.string.privacy_content))
                }
            },
            confirmButton = { TextButton(onClick = { showPrivacyDialog = false }) { Text(stringResource(R.string.btn_close)) } }
        )
    }

    // Términos con Scroll
    if (showTermsDialog) {
        AlertDialog(
            onDismissRequest = { showTermsDialog = false },
            title = { Text(stringResource(R.string.terms_title), fontWeight = FontWeight.Bold) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(stringResource(R.string.terms_content))
                }
            },
            confirmButton = { TextButton(onClick = { showTermsDialog = false }) { Text(stringResource(R.string.btn_close)) } }
        )
    }

    // Contacto Directo
    if (showContactDialog) {
        AlertDialog(
            onDismissRequest = { showContactDialog = false },
            title = { Text(stringResource(R.string.contact_title), fontWeight = FontWeight.Bold) },
            text = { Text(stringResource(R.string.contact_msg)) },
            confirmButton = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = {
                            val uri = Uri.parse("https://wa.me/${phoneNumber.replace("+", "")}?text=${Uri.encode(whatsappMsg)}")
                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                            showContactDialog = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                    ) {
                        Icon(Icons.Outlined.Message, null, tint = Color.White)
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.contact_whatsapp), color = Color.White)
                    }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = {
                            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber")))
                            showContactDialog = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Outlined.Phone, null)
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.contact_call))
                    }
                }
            },
            dismissButton = { TextButton(onClick = { showContactDialog = false }) { Text(stringResource(R.string.btn_close)) } }
        )
    }

    // Eliminar Cuenta (Seguridad)
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(R.string.delete_account_title), color = Color.Red, fontWeight = FontWeight.Bold) },
            text = { Text(stringResource(R.string.delete_account_msg)) },
            confirmButton = {
                Button(
                    onClick = { showDeleteDialog = false; onBack() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text(stringResource(R.string.btn_delete), color = Color.White)
                }
            },
            dismissButton = { TextButton(onClick = { showDeleteDialog = false }) { Text(stringResource(R.string.btn_close)) } }
        )
    }
}

// ==========================================
// 5. COMPONENTES (WIDGETS)
// ==========================================

@Composable
fun ItemConfig(
    icon: ImageVector,
    title: String,
    isSwitch: Boolean = false,
    switchChecked: Boolean = false,
    onSwitchChange: (Boolean) -> Unit = {},
    onClick: (() -> Unit)? = null
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        modifier = Modifier.fillMaxWidth().clickable(enabled = onClick != null) { onClick?.invoke() }
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary)
            Text(title, Modifier.weight(1f).padding(start = 16.dp))
            if (isSwitch) {
                Switch(checked = switchChecked, onCheckedChange = onSwitchChange)
            } else {
                Icon(Icons.Default.ArrowForwardIos, null, Modifier.size(16.dp), tint = Color.Gray)
            }
        }
    }
}

@Composable
fun LanguageSelectionDialog(currentCode: String, onDismiss: () -> Unit, onSelect: (String) -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(16.dp)) {
                Text(text = stringResource(R.string.config_select_language), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))
                val idiomas = listOf("es" to "Español", "en" to "English", "fr" to "Français", "ko" to "Coreano")
                idiomas.forEach { (code, name) ->
                    Row(Modifier.fillMaxWidth().clickable { onSelect(code); onDismiss() }.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = (code == currentCode), onClick = { onSelect(code); onDismiss() })
                        Text(name, Modifier.padding(start = 8.dp))
                    }
                }
            }
        }
    }
}