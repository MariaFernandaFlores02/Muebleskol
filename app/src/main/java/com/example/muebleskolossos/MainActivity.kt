package com.example.muebleskolossos

import android.os.Bundle
import android.content.Context
import android.content.res.Configuration
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

private var persistentLanguage = "es"

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val locale = Locale(persistentLanguage)
        val config = Configuration(newBase.resources.configuration)
        Locale.setDefault(locale)
        config.setLocale(locale)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val destinoPostReinicio = intent.getStringExtra("SCREEN_DESTINATION")
        val esReinicio = intent.hasExtra("SCREEN_DESTINATION")

        setContent {
            // ESTADOS GLOBALES
            var isDarkMode by rememberSaveable { mutableStateOf(false) }
            var currentLanguage by rememberSaveable { mutableStateOf(persistentLanguage) }
            var isNotificationsEnabled by rememberSaveable { mutableStateOf(true) }

            var isLoading by remember { mutableStateOf(!esReinicio) }
            var screenState by rememberSaveable { mutableStateOf(destinoPostReinicio ?: "login") }
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val scope = rememberCoroutineScope()

            LaunchedEffect(Unit) {
                if (!esReinicio) {
                    delay(2000)
                    isLoading = false
                }
            }

            // CONFIGURACIÓN DE COLORES (Como Facebook)
            val colorScheme = if (isDarkMode) {
                darkColorScheme(
                    primary = Color(0xFFD0BCFF),
                    background = Color(0xFF121212), // Fondo negro/gris oscuro
                    surface = Color(0xFF1E1E1E),    // Color de las tarjetas
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            } else {
                lightColorScheme(
                    primary = Color(0xFF6650a4),
                    background = Color(0xFFF2F2F2), // Fondo gris clarito
                    surface = Color.White,          // Color de las tarjetas
                    onBackground = Color.Black,
                    onSurface = Color.Black
                )
            }

            // APLICAMOS EL TEMA A TODA LA APP
            MaterialTheme(colorScheme = colorScheme) {
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background), contentAlignment = Alignment.Center) {
                        Image(painter = painterResource(id = R.drawable.kolossos), contentDescription = null, modifier = Modifier.size(200.dp))
                    }
                } else {
                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        gesturesEnabled = screenState in listOf("home", "productos", "conocer_mas", "perfil", "configuracion"),
                        drawerContent = {
                            ModalDrawerSheet {
                                Box(modifier = Modifier.fillMaxWidth().height(160.dp).background(Color(0xFFCBB6D9)), contentAlignment = Alignment.Center) {
                                    Image(painter = painterResource(id = R.drawable.kolossos), contentDescription = null, modifier = Modifier.size(120.dp))
                                }
                                HorizontalDivider()
                                NavigationDrawerItem(label = { Text(stringResource(R.string.menu_my_account)) }, selected = screenState == "perfil", onClick = { scope.launch { drawerState.close() }; screenState = "perfil" })
                                NavigationDrawerItem(label = { Text(stringResource(R.string.menu_settings)) }, selected = screenState == "configuracion", onClick = { scope.launch { drawerState.close() }; screenState = "configuracion" })
                                NavigationDrawerItem(label = { Text(stringResource(R.string.menu_logout)) }, selected = false, onClick = { scope.launch { drawerState.close(); screenState = "login" } })
                            }
                        }
                    ) {
                        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                            when (screenState) {
                                "login" -> LoginScreen(onToRegister = { screenState = "registro" }, onToForgot = { screenState = "recuperar" }, onToHome = { _, _, _ -> screenState = "home" })
                                "registro" -> RegistroScreen(onToAddress = { screenState = "direccion" }, onToLogin = { screenState = "login" })
                                "direccion" -> DireccionPagoScreen(onFinish = { screenState = "login" })
                                "recuperar" -> RecuperarPassScreen(onBack = { screenState = "login" }, onToVerify = { screenState = "verificar" })
                                "verificar" -> VerificarCodigoScreen(onBack = { screenState = "recuperar" }, onNext = { screenState = "restablecer" })
                                "restablecer" -> RestablecerPasswordScreen(onBack = { screenState = "login" })
                                "configuracion" -> ConfiguracionScreen(
                                    onBack = { screenState = "home" },
                                    isDarkMode = isDarkMode,
                                    onDarkModeChange = { isDarkMode = it },
                                    currentLanguageCode = currentLanguage,
                                    onLanguageChange = { nuevoIdioma ->
                                        persistentLanguage = nuevoIdioma
                                        val refresh = intent
                                        refresh.putExtra("SCREEN_DESTINATION", "configuracion")
                                        finish()
                                        startActivity(refresh)
                                    },
                                    isNotificationsEnabled = isNotificationsEnabled,
                                    onNotificationsChange = { isNotificationsEnabled = it }
                                )
                                "home", "productos", "conocer_mas", "perfil" -> HomeScreen(onNavigate = { screenState = it }, onOpenMenu = { scope.launch { drawerState.open() } }, currentScreen = screenState)
                            }
                        }
                    }
                }
            }
        }
    }
}

fun cambiarIdioma(context: Context, lenguaje: String) {
    val locale = Locale(lenguaje)
    Locale.setDefault(locale)
    val resources = context.resources
    val configuration = resources.configuration
    configuration.setLocale(locale)
    resources.updateConfiguration(configuration, resources.displayMetrics)
}