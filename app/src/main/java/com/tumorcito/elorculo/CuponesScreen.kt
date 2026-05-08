package com.tumorcito.elorculo

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.GenericShape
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
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tumorcito.elorculo.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun CuponesScreen(onBack: () -> Unit) {
    val initialCoupons = remember {
        listOf(
            CouponData(1, "Vale por un", "Café Tranquilo", Icons.Rounded.Coffee),
            CouponData(2, "Vale por 1", "Hora de Lectura", Icons.Rounded.Chair),
            CouponData(3, "Vale por un", "Masaje Relajante", Icons.Rounded.Spa),
            CouponData(4, "Vale por una", "Tarde de Pelis", Icons.Rounded.Movie),
            CouponData(5, "Vale por un", "Cena Especial", Icons.Rounded.Restaurant),
            CouponData(6, "Vale por un", "Día Sin Labores", Icons.Rounded.Weekend)
        )
    }

    val redeemedIds = remember { mutableStateListOf<Int>() }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showSuccessHeart by remember { mutableStateOf(false) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.Transparent,
        modifier = Modifier.fillMaxSize()
    ) { _ ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(PastelPink, SoftPeach)))
        ) {
            // Decorative elements
            Box(modifier = Modifier.fillMaxSize()) {
                Icon(
                    Icons.Rounded.Favorite, 
                    contentDescription = null, 
                    tint = MutedPink.copy(alpha = 0.2f),
                    modifier = Modifier.size(60.dp).offset(x = 300.dp, y = 100.dp)
                )
            }

            // Back Button
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás", tint = DeepRose)
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 80.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Tus Regalos,\nMamá",
                    style = MaterialTheme.typography.displayLarge,
                    color = DeepRose,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 32.dp, start = 16.dp, end = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(initialCoupons) { coupon ->
                        val isRedeemed = redeemedIds.contains(coupon.id)
                        TicketItem(
                            coupon = coupon,
                            isRedeemed = isRedeemed,
                            onRedeem = {
                                if (!isRedeemed) {
                                    redeemedIds.add(coupon.id)
                                    scope.launch {
                                        showSuccessHeart = true
                                        snackbarHostState.showSnackbar("¡Cupón \"${coupon.title}\" Canjeado! ❤️")
                                        delay(1500)
                                        showSuccessHeart = false
                                    }
                                }
                            }
                        )
                    }
                }
            }

            // Success Animation Overlay
            AnimatedVisibility(
                visible = showSuccessHeart,
                enter = fadeIn() + scaleIn(initialScale = 0.5f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)),
                exit = fadeOut() + scaleOut(targetScale = 1.5f),
                modifier = Modifier.align(Alignment.Center)
            ) {
                Icon(
                    Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = WarmCoral,
                    modifier = Modifier.size(150.dp)
                )
            }
        }
    }
}

data class CouponData(
    val id: Int,
    val prefix: String,
    val title: String,
    val icon: ImageVector
)

val TicketShape = GenericShape { size, _ ->
    val notchRadius = 15.dp.value
    val path = Path().apply {
        moveTo(0f, 0f)
        lineTo(size.width, 0f)
        lineTo(size.width, size.height / 2 - notchRadius)
        arcTo(
            rect = Rect(size.width - notchRadius, size.height / 2 - notchRadius, size.width + notchRadius, size.height / 2 + notchRadius),
            startAngleDegrees = 270f, sweepAngleDegrees = -180f, forceMoveTo = false
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        lineTo(0f, size.height / 2 + notchRadius)
        arcTo(
            rect = Rect(-notchRadius, size.height / 2 - notchRadius, notchRadius, size.height / 2 + notchRadius),
            startAngleDegrees = 90f, sweepAngleDegrees = -180f, forceMoveTo = false
        )
        lineTo(0f, 0f)
        close()
    }
    addPath(path)
}

@Composable
fun TicketItem(coupon: CouponData, isRedeemed: Boolean, onRedeem: () -> Unit) {
    val scale by animateFloatAsState(targetValue = if (isRedeemed) 0.98f else 1f, label = "scale")
    val bgColor by animateColorAsState(targetValue = if (isRedeemed) Color.LightGray.copy(0.2f) else Color.White, label = "color")

    Card(
        onClick = onRedeem,
        modifier = Modifier.fillMaxWidth().height(110.dp).scale(scale).shadow(if (isRedeemed) 1.dp else 4.dp, TicketShape),
        shape = TicketShape,
        colors = CardDefaults.cardColors(containerColor = bgColor),
        enabled = !isRedeemed
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    color = if (isRedeemed) Color.Gray.copy(0.1f) else WarmCoral.copy(0.1f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = if (isRedeemed) "USADO" else "CANJEABLE",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isRedeemed) Color.Gray else WarmCoral,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = coupon.prefix, style = MaterialTheme.typography.labelMedium, color = if (isRedeemed) Color.Gray else DeepRose.copy(0.7f))
                Text(text = coupon.title, style = MaterialTheme.typography.headlineMedium, fontSize = 22.sp, color = if (isRedeemed) Color.Gray else DeepRose, fontWeight = FontWeight.Bold)
            }
            Surface(
                modifier = Modifier.size(56.dp),
                color = if (isRedeemed) Color.LightGray.copy(0.5f) else SectionBg,
                shape = RoundedCornerShape(14.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(imageVector = if (isRedeemed) Icons.Rounded.CheckCircle else coupon.icon, contentDescription = null, tint = if (isRedeemed) Color.Gray else WarmCoral, modifier = Modifier.size(28.dp))
                }
            }
        }
    }
}
