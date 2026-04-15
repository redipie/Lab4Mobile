package com.example.lab4mobile.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab4mobile.R
import com.example.lab4mobile.data.Category
import com.example.lab4mobile.data.KaliningradCityData
import com.example.lab4mobile.ui.navigation.CityDestinations
import com.example.lab4mobile.ui.navigation.TopLevelDestination
import com.example.lab4mobile.ui.navigation.mainDestinations

@Composable
fun DrawerSheet(
    currentRoute: String?,
    onTopLevelClick: (TopLevelDestination) -> Unit,
    onCategoryClick: (Category) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.drawer_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = stringResource(R.string.drawer_section_main),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        mainDestinations.forEach { destination ->
            NavigationDrawerItem(
                label = { Text(text = stringResource(destination.labelRes)) },
                selected = currentRoute == destination.route,
                onClick = { onTopLevelClick(destination) },
                icon = {
                    Icon(
                        imageVector = iconFor(destination.icon),
                        contentDescription = null
                    )
                }
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.drawer_section_categories),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        KaliningradCityData.categories.forEach { category ->
            NavigationDrawerItem(
                label = { Text(text = stringResource(category.titleRes)) },
                selected = currentRoute == CityDestinations.category(category.id),
                onClick = { onCategoryClick(category) },
                icon = {
                    Icon(
                        imageVector = iconFor(category.icon),
                        contentDescription = null
                    )
                },
                badge = {
                    Text(text = category.recommendations.size.toString())
                }
            )
        }
    }
}
