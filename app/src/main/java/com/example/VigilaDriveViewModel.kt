package com.example

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

// Pantallas principales de la aplicación VigilaDrive
enum class AppScreen {
    INICIO,
    INSTRUCCIONES,
    PRUEBA,
    RESULTADO
}

// Estados internos de la fase de prueba
sealed interface TestState {
    object WaitingDelay : TestState
    data class CircleActive(val startTimeMs: Long) : TestState
    object TooEarly : TestState
}

class VigilaDriveViewModel : ViewModel() {

    private val _currentScreen = mutableStateOf(AppScreen.INICIO)
    val currentScreen: State<AppScreen> = _currentScreen

    private val _testState = mutableStateOf<TestState>(TestState.WaitingDelay)
    val testState: State<TestState> = _testState

    private val _currentAttempt = mutableStateOf(1)
    val currentAttempt: State<Int> = _currentAttempt

    private val _falseStartsCount = mutableStateOf(0)
    val falseStartsCount: State<Int> = _falseStartsCount

    val maxAttempts = 10

    // Tiempos registrados para cada intento (en milisegundos)
    val reactionTimes = mutableStateListOf<Long>()

    private var activeTimerJob: Job? = null

    // Respuestas consideradas lentas (tiempo de reacción superior a 400ms)
    val slowResponsesCount: Int
        get() = reactionTimes.count { it > 400 }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
        if (screen == AppScreen.PRUEBA) {
            resetTest()
        }
    }

    private fun resetTest() {
        reactionTimes.clear()
        _falseStartsCount.value = 0
        _currentAttempt.value = 1
        startWaitingPhase()
    }

    fun startWaitingPhase() {
        activeTimerJob?.cancel()
        _testState.value = TestState.WaitingDelay
        
        activeTimerJob = viewModelScope.launch {
            // Espera aleatoria de 1.5 a 4.0 segundos
            val randomDelay = Random.nextLong(1500, 4000)
            delay(randomDelay)
            // Activar círculo
            _testState.value = TestState.CircleActive(System.currentTimeMillis())
        }
    }

    fun handleCircleTapped() {
        val currentState = _testState.value
        if (currentState is TestState.CircleActive) {
            val reactionTime = System.currentTimeMillis() - currentState.startTimeMs
            reactionTimes.add(reactionTime)
            
            activeTimerJob?.cancel()
            
            if (_currentAttempt.value < maxAttempts) {
                _currentAttempt.value += 1
                startWaitingPhase()
            } else {
                navigateTo(AppScreen.RESULTADO)
            }
        }
    }

    fun handleEarlyTap() {
        val currentState = _testState.value
        if (currentState is TestState.WaitingDelay) {
            // Cancelamos el temporizador activo
            activeTimerJob?.cancel()
            
            // Incrementar falsos inicios
            _falseStartsCount.value += 1
            
            // Forzamos estado de advertencia por infracción/anticipación
            _testState.value = TestState.TooEarly
            
            // Reanudamos la espera después de una penalización corta de 1.2 segundos
            activeTimerJob = viewModelScope.launch {
                delay(1200)
                startWaitingPhase()
            }
        }
    }

    val averageReactionTime: Long
        get() = if (reactionTimes.isEmpty()) 0L else reactionTimes.average().toLong()

    fun getSafetyStatus(): SafetyStatus {
        val avg = averageReactionTime
        return when {
            avg == 0L -> SafetyStatus.VERDE
            avg < 320 -> SafetyStatus.VERDE
            avg in 320..500 -> SafetyStatus.AMARILLO
            else -> SafetyStatus.ROJO
        }
    }
}

enum class SafetyStatus(val label: String, val description: String) {
    VERDE(
        "Normal",
        "Tus reflejos están en un nivel óptimo. No hay señales de fatiga que comprometan tu seguridad al conducir. ¡Buen viaje!"
    ),
    AMARILLO(
        "Advertencia",
        "Tus reflejos muestran ligera lentitud. Te sugerimos estirarte un momento, tomar agua, descansar o activar aire frío antes de continuar."
    ),
    ROJO(
        "Posible fatiga",
        "Indicios severos de fatiga. Conducir en estas condiciones reduce gravemente tu tiempo de reacción. Recomendamos descansar al menos 20 minutos."
    )
}
