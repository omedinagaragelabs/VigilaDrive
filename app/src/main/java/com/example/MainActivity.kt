package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    VigilaDriveApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun VigilaDriveApp(
    modifier: Modifier = Modifier,
    viewModel: VigilaDriveViewModel = viewModel()
) {
    val currentScreen by viewModel.currentScreen

    Box(modifier = modifier.fillMaxSize()) {
        when (currentScreen) {
            AppScreen.INICIO -> InicioScreen(
                onStartTest = { viewModel.navigateTo(AppScreen.INSTRUCCIONES) }
            )
            AppScreen.INSTRUCCIONES -> InstruccionesScreen(
                onBeginTest = { viewModel.navigateTo(AppScreen.PRUEBA) }
            )
            AppScreen.PRUEBA -> PruebaScreen(
                viewModel = viewModel
            )
            AppScreen.RESULTADO -> ResultadoScreen(
                viewModel = viewModel,
                onRestart = { viewModel.navigateTo(AppScreen.PRUEBA) },
                onGoHome = { viewModel.navigateTo(AppScreen.INICIO) }
            )
        }
    }
}

@Composable
fun InicioScreen(
    onStartTest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueLightBG)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "VigilaDrive",
                fontSize = 38.sp,
                fontWeight = FontWeight.Black,
                color = BluePrimary,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "SEGURIDAD EN CONDUCCIÓN",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = BlueSecondary,
                letterSpacing = 2.sp,
                modifier = Modifier
                    .background(Color(0xFFDBEAFE), shape = RoundedCornerShape(4.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Box {
                    Image(
                        painter = painterResource(id = R.drawable.img_truck_hero),
                        contentDescription = "Camión VigilaDrive",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color(0xBB0F172A))
                                )
                            )
                    )
                    Text(
                        text = "VIGILANCIA EN RUTA",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        letterSpacing = 1.5.sp,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Prueba rápida de reacción para detectar señales de fatiga antes de conducir.",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = BlueDarkBG,
                modifier = Modifier.padding(horizontal = 8.dp),
                lineHeight = 28.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "La fatiga disminuye tus reflejos en la carretera. Haz una evaluación simple de 10 toques antes de poner en marcha tu vehículo.",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp),
                lineHeight = 20.sp
            )
        }

        Button(
            onClick = onStartTest,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .shadow(6.dp, RoundedCornerShape(16.dp))
                .testTag("iniciar_prueba_button"),
            colors = ButtonDefaults.buttonColors(containerColor = BlueSecondary),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Iniciar prueba",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun InstruccionesScreen(
    onBeginTest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueLightBG)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Instrucciones",
                tint = BlueSecondary,
                modifier = Modifier
                    .size(80.dp)
                    .background(Color(0xFFDBEAFE), CircleShape)
                    .padding(16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Instrucciones de Prueba",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BluePrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Espera a que aparezca el círculo en pantalla. Cuando aparezca, tócalo lo más rápido posible. No toques antes.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = BlueDarkBG,
                        textAlign = TextAlign.Center,
                        lineHeight = 26.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .background(Color(0xFFFEF3C7), shape = RoundedCornerShape(8.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Atención",
                    tint = Color(0xFFD97706),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Nota: Tocar la pantalla antes de tiempo registrará falso inicio.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF92400E)
                )
            }
        }

        Button(
            onClick = onBeginTest,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .shadow(6.dp, RoundedCornerShape(16.dp))
                .testTag("comenzar_prueba_button"),
            colors = ButtonDefaults.buttonColors(containerColor = BlueSecondary),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Comenzar",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun PruebaScreen(
    viewModel: VigilaDriveViewModel
) {
    val state by viewModel.testState
    val attempt by viewModel.currentAttempt
    val total = viewModel.maxAttempts

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                if (state is TestState.WaitingDelay) {
                    viewModel.handleEarlyTap()
                }
            }
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "PRUEBA EN PROGRESO",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Intento $attempt de $total",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BluePrimary
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Progress Bar indices
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 1..total) {
                    val isPast = i < attempt
                    val isCurrent = i == attempt
                    val dotColor = when {
                        isPast -> BlueSecondary
                        isCurrent -> BlueAccent
                        else -> Color(0xFFE2E8F0)
                    }
                    val dotWidth = if (isCurrent) 28.dp else 12.dp

                    Box(
                        modifier = Modifier
                            .height(6.dp)
                            .width(dotWidth)
                            .background(dotColor, RoundedCornerShape(3.dp))
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .height(380.dp),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is TestState.WaitingDelay -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            color = BlueSecondary,
                            strokeWidth = 3.dp,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "Espera…",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = BluePrimary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "El círculo azul aparecerá en cualquier momento.",
                            fontSize = 14.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }
                is TestState.TooEarly -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .background(Color(0xFFFEF2F2), shape = RoundedCornerShape(24.dp))
                            .border(2.dp, SafetyRed, shape = RoundedCornerShape(24.dp))
                            .padding(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Advertencia",
                            tint = SafetyRed,
                            modifier = Modifier.size(54.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "¡Demasiado pronto!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SafetyRed
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Presiona únicamente cuando aparezca el círculo azul.",
                            fontSize = 14.sp,
                            color = Color(0xFF991B1B),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                is TestState.CircleActive -> {
                    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                    val scale by infiniteTransition.animateFloat(
                        initialValue = 0.94f,
                        targetValue = 1.06f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(450, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "scale"
                    )

                    Box(
                        modifier = Modifier
                            .size((160 * scale).dp)
                            .shadow(16.dp, CircleShape)
                            .background(BlueSecondary, CircleShape)
                            .border(6.dp, Color(0xFFDBEAFE), CircleShape)
                            .clickable {
                                viewModel.handleCircleTapped()
                            }
                            .testTag("circulo_reaccion_target"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "¡TOCA!",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = "Mantén la vista en el centro de la pantalla.",
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }
    }
}

@Composable
fun ResultadoScreen(
    viewModel: VigilaDriveViewModel,
    onRestart: () -> Unit,
    onGoHome: () -> Unit
) {
    val averageTime = viewModel.averageReactionTime
    val safetyStatus = viewModel.getSafetyStatus()
    val listTimes = viewModel.reactionTimes
    val falseStarts = viewModel.falseStartsCount.value
    val slowResponses = viewModel.slowResponsesCount

    val (statusColor, statusBg, labelES) = when (safetyStatus) {
        SafetyStatus.VERDE -> {
            listOf(SafetyGreen, Color(0xFFECFDF5), "Normal")
        }
        SafetyStatus.AMARILLO -> {
            listOf(SafetyYellow, Color(0xFFFFFBEB), "Advertencia")
        }
        SafetyStatus.ROJO -> {
            listOf(SafetyRed, Color(0xFFFEF2F2), "Posible fatiga")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueLightBG)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(bottom = 8.dp)
        ) {
            item {
                Text(
                    text = "Resultado",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BluePrimary,
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                // Semaphore Big visual badge status
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = statusBg as Color),
                    border = BorderStroke(2.dp, statusColor as Color)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Colored semaphore circle indicator with check/warning sign inside
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(statusColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = when (safetyStatus) {
                                    SafetyStatus.VERDE -> "✓"
                                    SafetyStatus.AMARILLO -> "!"
                                    SafetyStatus.ROJO -> "⚠️"
                                },
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = labelES as String,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = statusColor
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = safetyStatus.description,
                            fontSize = 14.sp,
                            color = BlueDarkBG,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Medium,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            item {
                // Statistical results list cards
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        // Raw response time
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(0xFFEFF6FF), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("🕒", fontSize = 18.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Tiempo promedio",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = BlueDarkBG
                                )
                            }
                            Text(
                                text = "$averageTime ms",
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                color = BluePrimary
                            )
                        }

                        HorizontalDivider(color = Color(0xFFF1F5F9))

                        // Slow responses row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(0xFFFFFBEB), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("🟡", fontSize = 16.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Respuestas lentas",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = BlueDarkBG
                                )
                            }
                            Text(
                                text = "$slowResponses",
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                color = if (slowResponses > 0) SafetyYellow else BlueDarkBG
                            )
                        }

                        HorizontalDivider(color = Color(0xFFF1F5F9))

                        // False starts (falsos inicios) row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(0xFFFEF2F2), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("🛑", fontSize = 16.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Falsos inicios",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = BlueDarkBG
                                )
                            }
                            Text(
                                text = "$falseStarts",
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                color = if (falseStarts > 0) SafetyRed else BlueDarkBG
                            )
                        }
                    }
                }
            }

            item {
                // Info recommendation footer
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("ℹ️", fontSize = 20.sp, modifier = Modifier.padding(end = 12.dp))
                        Text(
                            text = when (safetyStatus) {
                                SafetyStatus.VERDE -> "Sigue así, estás en excelente estado para conducir de manera segura."
                                SafetyStatus.AMARILLO -> "Atención: Tus reflejos están ligeramente reducidos. Toma agua y pon atención a la carretera."
                                SafetyStatus.ROJO -> "Peligro: No es recomendable conducir ahora. Haz una pausa de descanso de inmediato."
                            },
                            fontSize = 12.sp,
                            color = BlueDarkBG,
                            fontWeight = FontWeight.Medium,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }

        // Action block buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .shadow(3.dp, RoundedCornerShape(16.dp))
                    .testTag("repetir_prueba_button"),
                colors = ButtonDefaults.buttonColors(containerColor = BlueSecondary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Repetir prueba",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            OutlinedButton(
                onClick = onGoHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("volver_inicio_button"),
                border = BorderStroke(1.5.dp, BlueSecondary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = BlueSecondary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Volver al inicio",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = BlueSecondary
                    )
                }
            }
        }
    }
}
