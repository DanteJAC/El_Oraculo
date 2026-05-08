package com.tumorcito.elorculo

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tumorcito.elorculo.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun MomentoPausaScreen(onBack: () -> Unit) {
    var showAnimation by remember { mutableStateOf(false) }
    var currentMessage by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val messages = listOf(
        "Eres la mejor mamá del mundo ❤️",
        "Gracias por tu amor infinito ✨",
        "Tu sonrisa ilumina mis días 🌸",
        "Eres mi inspiración diaria 🌟",
        "Te quiero muchísimo, mamá 💕",
        "Hoy es un día para consentirte ☕",
        "Gracias por estar siempre ahí 🤗",
        "Eres pura luz y alegría ☀️",
        "Tu abrazo es mi lugar favorito 🫂"
    )

    val icons = listOf(
        Icons.Rounded.Favorite,
        Icons.Rounded.LocalFlorist,
        Icons.Rounded.Star,
        Icons.Rounded.Face,
        Icons.Rounded.AutoAwesome,
        Icons.Rounded.ThumbUp,
        Icons.Rounded.Celebration
    )

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(PastelPink, SoftPeach)))
    ) {
        val screenWidth = maxWidth
        val screenHeight = maxHeight

        // Back Button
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
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Tómate un descanso,\nMamá",
                style = MaterialTheme.typography.displayLarge,
                color = DeepRose,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Glowing Button
            val infiniteTransition = rememberInfiniteTransition(label = "glow")
            val glowScale by infiniteTransition.animateFloat(
                initialValue = 1f,
                targetValue = 1.2f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1200, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "scale"
            )

            Box(contentAlignment = Alignment.Center) {
                // Glow effect layers
                repeat(3) { i ->
                    Box(
                        modifier = Modifier
                            .size(170.dp + (i * 20).dp)
                            .scale(glowScale - (i * 0.05f))
                            .background(GentleGold.copy(alpha = 0.2f / (i + 1)), CircleShape)
                    )
                }

                Surface(
                    onClick = {
                        if (!showAnimation) {
                            scope.launch {
                                currentMessage = messages.random()
                                showAnimation = true
                                delay(4000)
                                showAnimation = false
                            }
                        }
                    },
                    modifier = Modifier
                        .size(160.dp)
                        .shadow(12.dp, CircleShape),
                    shape = CircleShape,
                    color = GentleGold
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Presiona para\nAmor",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepRose,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(64.dp))

            AnimatedVisibility(
                visible = showAnimation,
                enter = fadeIn(animationSpec = tween(500)) + scaleIn(initialScale = 0.8f),
                exit = fadeOut(animationSpec = tween(500))
            ) {
                Card(
                    modifier = Modifier.padding(horizontal = 32.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = SectionBg.copy(alpha = 0.8f))
                ) {
                    Text(
                        text = currentMessage,
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepRose,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        }

        // Floating Animations
        if (showAnimation) {
            repeat(20) {
                FloatingIcon(icons.random(), screenWidth, screenHeight)
            }
        }
    }
}

@Composable
fun FloatingIcon(icon: ImageVector, screenWidth: androidx.compose.ui.unit.Dp, screenHeight: androidx.compose.ui.unit.Dp) {
    val duration = remember { Random.nextInt(3000, 6000) }
    val delay = remember { Random.nextInt(0, 1000) }
    val startX = remember { Random.nextFloat() }
    
    val infiniteTransition = rememberInfiniteTransition(label = "float")
    
    val yOffset by infiniteTransition.animateFloat(
        initialValue = 1.1f,
        targetValue = -0.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(duration, delayMillis = delay, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "y"
    )

    val xOffset by infiniteTransition.animateFloat(
        initialValue = startX,
        targetValue = startX + (Random.nextFloat() * 0.4f - 0.2f),
        animationSpec = infiniteRepeatable(
            animation = tween(duration, delayMillis = delay, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "x"
    )

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, delayMillis = delay, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = WarmCoral.copy(alpha = alpha * 0.6f),
        modifier = Modifier
            .size(Random.nextInt(20, 50).dp)
            .offset(
                x = (screenWidth.value * xOffset).dp,
                y = (screenHeight.value * yOffset).dp
            )
    )
}
