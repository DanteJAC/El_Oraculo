package com.tumorcito.elorculo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tumorcito.elorculo.ui.theme.*

@Composable
fun MainScreen(
    onNavigateToPausa: () -> Unit,
    onNavigateToDecididor: (String) -> Unit,
    onNavigateToCupones: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(PastelPink, SoftPeach)
                    )
                )
        ) {
            DecorativeElements()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(48.dp))
                
                Text(
                    text = "¡Feliz Día,\nMamá!",
                    style = MaterialTheme.typography.displayLarge,
                    color = DeepRose,
                    textAlign = TextAlign.Center,
                    lineHeight = 44.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Momento de Pausa Button
                Surface(
                    onClick = onNavigateToPausa,
                    modifier = Modifier
                        .size(180.dp)
                        .clip(CircleShape),
                    color = GentleGold,
                    shape = CircleShape,
                    shadowElevation = 12.dp,
                    tonalElevation = 4.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Momento\nde Pausa",
                            style = MaterialTheme.typography.headlineMedium,
                            color = DeepRose,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                        // Simple Sparkles (dots)
                        repeat(4) { i ->
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .align(if(i % 2 == 0) Alignment.TopEnd else Alignment.BottomStart)
                                    .padding(if(i < 2) 20.dp else 40.dp)
                                    .background(Color.White, CircleShape)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Bottom Content Area
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                    colors = CardDefaults.cardColors(containerColor = SectionBg.copy(alpha = 0.95f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ActionItem(Icons.Rounded.Movie, "Decidir Película", { onNavigateToDecididor("pelicula") })
                            ActionItem(Icons.Rounded.Restaurant, "Cena Rápida", { onNavigateToDecididor("cena") })
                            ActionItem(Icons.Rounded.Public, "Plan de Fin de Semana", { onNavigateToDecididor("plan") })
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Text(
                            text = "Cupones Digitales",
                            style = MaterialTheme.typography.headlineMedium,
                            color = DeepRose,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        val previewCoupons = listOf(
                            Coupon("Vale por un", "Café Tranquilo", Icons.Rounded.Coffee),
                            Coupon("Vale por 1", "Hora de Lectura", Icons.Rounded.Chair),
                            Coupon("Vale por un", "Masaje Relajante", Icons.Rounded.Spa)
                        )

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(previewCoupons) { coupon ->
                                CouponItem(coupon, onNavigateToCupones)
                            }
                        }
                        
                        Spacer(modifier = Modifier.weight(1f))
                        
                        Text(
                            text = "Desarrollado con amor para Mamá - Mayo 2026",
                            style = MaterialTheme.typography.labelMedium,
                            color = DeepRose.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DecorativeElements() {
    Box(modifier = Modifier.fillMaxSize()) {
        Icon(
            Icons.Rounded.Favorite, 
            contentDescription = null, 
            tint = MutedPink.copy(alpha = 0.3f),
            modifier = Modifier.size(40.dp).offset(x = 30.dp, y = 100.dp)
        )
        Icon(
            Icons.Rounded.LocalFlorist, 
            contentDescription = null, 
            tint = WarmCoral.copy(alpha = 0.3f),
            modifier = Modifier.size(50.dp).offset(x = 320.dp, y = 150.dp)
        )
    }
}

@Composable
fun ActionItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .size(width = 95.dp, height = 105.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                color = PastelPink,
                shape = CircleShape
            ) {
                Icon(icon, contentDescription = null, tint = WarmCoral, modifier = Modifier.padding(8.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = DeepRose,
                textAlign = TextAlign.Center,
                lineHeight = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

data class Coupon(val prefix: String, val title: String, val icon: ImageVector)

@Composable
fun CouponItem(coupon: Coupon, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(75.dp),
        colors = CardDefaults.cardColors(containerColor = CouponCardBg),
        shape = RoundedCornerShape(16.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(DeepRose.copy(0.1f), DeepRose.copy(0.05f))))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = coupon.prefix, 
                    style = MaterialTheme.typography.labelMedium, 
                    color = DeepRose.copy(alpha = 0.7f)
                )
                Text(
                    text = coupon.title, 
                    style = MaterialTheme.typography.titleLarge, 
                    color = DeepRose, 
                    fontWeight = FontWeight.Bold
                )
            }
            Icon(
                coupon.icon, 
                contentDescription = null, 
                tint = WarmCoral, 
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun MainScreenPreview() {
    ElOráculoTheme {
        MainScreen({}, {}, {})
    }
}
