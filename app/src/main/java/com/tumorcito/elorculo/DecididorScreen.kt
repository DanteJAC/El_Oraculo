package com.tumorcito.elorculo

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tumorcito.elorculo.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun DecididorScreen(type: String, onBack: () -> Unit) {
    val activities = when (type) {
        "cena" -> listOf(
            "Pizza Casera",
            "Sushi",
            "Pasta Italiana",
            "Tacos",
            "Hamburguesas",
            "Ensalada César",
            "Comida China",
            "Tapas"
        )
        "pelicula" -> listOf(
            "Comedia",
            "Drama",
            "Acción",
            "Romance",
            "Documental",
            "Musical",
            "Fantasía",
            "Clásica"
        )
        "plan" -> listOf(
            "Picnic",
            "Zoológico",
            "Museo",
            "Caminata",
            "Playa",
            "Centro Comercial",
            "Parque de Diversiones",
            "Pueblo Mágico"
        )
        else -> listOf(
            "Cena Romántica",
            "Noche de Cine",
            "Paseo al Parque",
            "Tarde de Café",
            "Día de Spa",
            "Lectura Tranquila",
            "Caminata",
            "Piknik"
        )
    }

    val title = when (type) {
        "cena" -> "¿Qué cenaremos hoy?"
        "pelicula" -> "¿Qué peli veremos?"
        "plan" -> "¿A dónde vamos?"
        else -> "¿Qué haremos hoy?"
    }

    val colors = listOf(
        Color(0xFFFFB6C1), // LightPink
        Color(0xFFFFA07A), // LightSalmon
        Color(0xFFFFD700), // Gold
        Color(0xFF98FB98), // PaleGreen
        Color(0xFFAFEEEE), // PaleTurquoise
        Color(0xFFDDA0DD), // Plum
        Color(0xFFF0E68C), // Khaki
        Color(0xFFFFE4E1)  // MistyRose
    )

    val scope = rememberCoroutineScope()
    val rotationAnim = remember { Animatable(0f) }
    var isSpinning by remember { mutableStateOf(false) }
    var resultMessage by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(PastelPink, SoftPeach)))
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .statusBarsPadding()
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás", tint = DeepRose)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "$title\nMamá",
                style = MaterialTheme.typography.displayLarge,
                color = DeepRose,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            Box(contentAlignment = Alignment.Center) {
                // The Wheel
                WheelCanvas(
                    activities = activities,
                    colors = colors,
                    rotation = rotationAnim.value
                )

                // The Pointer
                Pointer()

                // Spin Button in the center
                Surface(
                    onClick = {
                        if (!isSpinning) {
                            scope.launch {
                                isSpinning = true
                                resultMessage = ""
                                // At least 5 full rotations + random angle
                                val targetRotation = rotationAnim.value + 360f * 5 + Random.nextInt(0, 360)
                                rotationAnim.animateTo(
                                    targetValue = targetRotation,
                                    animationSpec = tween(
                                        durationMillis = 3000,
                                        easing = FastOutSlowInEasing
                                    )
                                )
                                isSpinning = false
                                
                                // Calculate result
                                val finalRotation = rotationAnim.value % 360
                                val sectionSize = 360f / activities.size
                                val index = (((270 - finalRotation) % 360 + 360) % 360 / sectionSize).toInt()
                                resultMessage = "¡Hoy toca: ${activities[index]}!"
                            }
                        }
                    },
                    modifier = Modifier
                        .size(80.dp)
                        .shadow(8.dp, CircleShape),
                    shape = CircleShape,
                    color = Color.White
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Rounded.PlayArrow,
                            contentDescription = "Spin",
                            tint = WarmCoral,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            if (resultMessage.isNotEmpty()) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = SectionBg.copy(alpha = 0.9f)),
                    modifier = Modifier.padding(horizontal = 32.dp)
                ) {
                    Text(
                        text = resultMessage,
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepRose,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun WheelCanvas(activities: List<String>, colors: List<Color>, rotation: Float) {
    Canvas(
        modifier = Modifier
            .size(320.dp)
            .rotate(rotation)
    ) {
        val canvasSize = size.minDimension
        val radius = canvasSize / 2
        val sectionAngle = 360f / activities.size

        for (i in activities.indices) {
            drawArc(
                color = colors[i % colors.size],
                startAngle = i * sectionAngle,
                sweepAngle = sectionAngle,
                useCenter = true,
                size = Size(canvasSize, canvasSize)
            )
        }

        // Draw labels
        for (i in activities.indices) {
            val angle = (i * sectionAngle + sectionAngle / 2) * (PI / 180).toFloat()
            val textRadius = radius * 0.65f
            val x = center.x + textRadius * cos(angle)
            val y = center.y + textRadius * sin(angle)

            drawContext.canvas.nativeCanvas.apply {
                save()
                // Rotate text to follow slice direction
                rotate(i * sectionAngle + sectionAngle / 2, x, y)
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.DKGRAY
                    textSize = 10.sp.toPx()
                    textAlign = android.graphics.Paint.Align.CENTER
                    typeface = android.graphics.Typeface.DEFAULT_BOLD
                }
                drawText(activities[i], x, y, paint)
                restore()
            }
        }
        
        // Outer border
        drawCircle(
            color = DeepRose,
            radius = radius,
            style = Stroke(width = 4.dp.toPx())
        )
    }
}

@Composable
fun Pointer() {
    Canvas(modifier = Modifier.size(40.dp).offset(y = (-165).dp)) {
        val path = Path().apply {
            moveTo(size.width / 2, size.height)
            lineTo(0f, 0f)
            lineTo(size.width, 0f)
            close()
        }
        drawPath(path, color = DeepRose)
    }
}
