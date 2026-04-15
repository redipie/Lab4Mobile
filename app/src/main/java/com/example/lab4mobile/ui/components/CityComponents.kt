package com.example.lab4mobile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lab4mobile.data.Category
import com.example.lab4mobile.data.CityIcon
import com.example.lab4mobile.data.Recommendation

@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconBadge(icon = category.icon)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(category.titleRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(category.descriptionRes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun RecommendationCard(
    recommendation: Recommendation,
    category: Category,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column {
            PlaceImage(
                recommendation = recommendation,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconBadge(icon = recommendation.icon)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(recommendation.titleRes),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(recommendation.descriptionRes),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun PlaceImage(
    recommendation: Recommendation,
    modifier: Modifier = Modifier
) {
    val colors = placeImageColors(recommendation.id)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(
                brush = Brush.linearGradient(colors = colors)
            )
    ) {
        Image(
            painter = painterResource(recommendation.imageRes),
            contentDescription = stringResource(recommendation.titleRes),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun SettingSwitchCard(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(shape = RoundedCornerShape(24.dp), tonalElevation = 2.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun IconBadge(
    icon: CityIcon,
    size: Dp = 48.dp
) {
    Box(
        modifier = Modifier
            .size(size)
            .background(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = iconFor(icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(size * 0.5f)
        )
    }
}

fun iconFor(icon: CityIcon): ImageVector = when (icon) {
    CityIcon.Home -> Icons.Filled.Home
    CityIcon.Categories -> Icons.Filled.Category
    CityIcon.Museums -> Icons.Filled.AccountBalance
    CityIcon.Cafes -> Icons.Filled.Coffee
    CityIcon.Parks -> Icons.Filled.Park
    CityIcon.Family -> Icons.Filled.ChildCare
    CityIcon.Shopping -> Icons.Filled.ShoppingBag
    CityIcon.About -> Icons.Filled.Info
    CityIcon.Settings -> Icons.Filled.Settings
    CityIcon.Place -> Icons.Filled.Place
}

private fun placeImageColors(placeId: String): List<Color> {
    return when (placeId) {
        "ocean" -> listOf(Color(0xFF0D47A1), Color(0xFF26A69A))
        "amber" -> listOf(Color(0xFFFF8F00), Color(0xFFFFD54F))
        "cathedral" -> listOf(Color(0xFF5D4037), Color(0xFFFFB74D))
        "friedland" -> listOf(Color(0xFF37474F), Color(0xFF90A4AE))
        "croissant" -> listOf(Color(0xFF8D6E63), Color(0xFFFFCC80))
        "britannica" -> listOf(Color(0xFF1B5E20), Color(0xFFA5D6A7))
        "port_o" -> listOf(Color(0xFF006064), Color(0xFF80DEEA))
        "madam" -> listOf(Color(0xFFAD1457), Color(0xFFF8BBD0))
        "central_park" -> listOf(Color(0xFF2E7D32), Color(0xFFC5E1A5))
        "upper_pond" -> listOf(Color(0xFF0277BD), Color(0xFF81D4FA))
        "yuzhny" -> listOf(Color(0xFF33691E), Color(0xFFFFF59D))
        "botanical" -> listOf(Color(0xFF00695C), Color(0xFFA5D6A7))
        "zoo" -> listOf(Color(0xFF4E342E), Color(0xFFFFAB91))
        "yunost" -> listOf(Color(0xFF1565C0), Color(0xFFFFF176))
        "planetarium" -> listOf(Color(0xFF283593), Color(0xFF9575CD))
        "puppet" -> listOf(Color(0xFFC62828), Color(0xFFFFCCBC))
        "europe" -> listOf(Color(0xFF455A64), Color(0xFFCFD8DC))
        "plaza" -> listOf(Color(0xFF6A1B9A), Color(0xFFE1BEE7))
        "baltia" -> listOf(Color(0xFF0D47A1), Color(0xFFB3E5FC))
        "akropol" -> listOf(Color(0xFF263238), Color(0xFFFFE082))
        else -> listOf(Color(0xFF0D47A1), Color(0xFF80CBC4))
    }
}
