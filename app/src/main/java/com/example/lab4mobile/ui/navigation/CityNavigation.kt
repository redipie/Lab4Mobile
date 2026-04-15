package com.example.lab4mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab4mobile.R
import com.example.lab4mobile.data.CityIcon
import com.example.lab4mobile.data.KaliningradCityData
import com.example.lab4mobile.ui.screens.AboutScreen
import com.example.lab4mobile.ui.screens.CategoriesScreen
import com.example.lab4mobile.ui.screens.CategoryScreen
import com.example.lab4mobile.ui.screens.EmptyStateScreen
import com.example.lab4mobile.ui.screens.HomeScreen
import com.example.lab4mobile.ui.screens.RecommendationDetailScreen
import com.example.lab4mobile.ui.screens.SettingsScreen
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.Modifier

sealed class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val icon: CityIcon
) {
    data object Home : TopLevelDestination("home", R.string.nav_home, CityIcon.Home)
    data object Categories : TopLevelDestination("categories", R.string.nav_categories, CityIcon.Categories)
    data object About : TopLevelDestination("about", R.string.nav_about, CityIcon.About)
    data object Settings : TopLevelDestination("settings", R.string.nav_settings, CityIcon.Settings)
}

val mainDestinations = listOf(
    TopLevelDestination.Home,
    TopLevelDestination.Categories,
    TopLevelDestination.About,
    TopLevelDestination.Settings
)

object CityDestinations {
    const val categoryIdArg = "categoryId"
    const val recommendationIdArg = "recommendationId"
    const val categoryRoute = "category/{$categoryIdArg}"
    const val recommendationRoute = "recommendation/{$categoryIdArg}/{$recommendationIdArg}"

    fun category(categoryId: String) = "category/$categoryId"

    fun recommendation(categoryId: String, recommendationId: String) =
        "recommendation/$categoryId/$recommendationId"
}

@Composable
fun CityNavHost(
    navController: NavHostController,
    innerPadding: PaddingValues,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = TopLevelDestination.Home.route,
        modifier = Modifier
    ) {
        composable(TopLevelDestination.Home.route) {
            HomeScreen(
                contentPadding = innerPadding,
                onCategoryClick = { categoryId ->
                    navController.navigate(CityDestinations.category(categoryId))
                }
            )
        }
        composable(TopLevelDestination.Categories.route) {
            CategoriesScreen(
                contentPadding = innerPadding,
                onCategoryClick = { categoryId ->
                    navController.navigate(CityDestinations.category(categoryId))
                }
            )
        }
        composable(TopLevelDestination.About.route) {
            AboutScreen(contentPadding = innerPadding)
        }
        composable(TopLevelDestination.Settings.route) {
            SettingsScreen(
                contentPadding = innerPadding,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange
            )
        }
        composable(
            route = CityDestinations.categoryRoute,
            arguments = listOf(navArgument(CityDestinations.categoryIdArg) {})
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString(CityDestinations.categoryIdArg).orEmpty()
            val category = KaliningradCityData.categoryById(categoryId)
            if (category != null) {
                CategoryScreen(
                    category = category,
                    contentPadding = innerPadding,
                    onRecommendationClick = { recommendation ->
                        navController.navigate(
                            CityDestinations.recommendation(category.id, recommendation.id)
                        )
                    }
                )
            } else {
                EmptyStateScreen(
                    contentPadding = innerPadding,
                    title = stringResource(R.string.not_found_title),
                    description = stringResource(R.string.not_found_category_description)
                )
            }
        }
        composable(
            route = CityDestinations.recommendationRoute,
            arguments = listOf(
                navArgument(CityDestinations.categoryIdArg) {},
                navArgument(CityDestinations.recommendationIdArg) {}
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString(CityDestinations.categoryIdArg).orEmpty()
            val recommendationId = backStackEntry.arguments?.getString(CityDestinations.recommendationIdArg).orEmpty()
            val category = KaliningradCityData.categoryById(categoryId)
            val recommendation = KaliningradCityData.recommendationById(categoryId, recommendationId)
            if (category != null && recommendation != null) {
                RecommendationDetailScreen(
                    category = category,
                    recommendation = recommendation,
                    contentPadding = innerPadding
                )
            } else {
                EmptyStateScreen(
                    contentPadding = innerPadding,
                    title = stringResource(R.string.not_found_title),
                    description = stringResource(R.string.not_found_place_description)
                )
            }
        }
    }
}

fun NavHostController.navigateToTopLevel(route: String) {
    val currentRoute = currentBackStackEntry?.destination?.route
    if (currentRoute == route) {
        return
    }

    if (route == TopLevelDestination.Home.route) {
        if (!popBackStack(route, inclusive = false)) {
            navigate(route) {
                popUpTo(graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
        return
    }

    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

fun isSelectedTopLevelDestination(destination: NavDestination?, route: String): Boolean {
    return when (route) {
        TopLevelDestination.Categories.route -> destination.isInHierarchy(route) ||
            destination?.route == CityDestinations.categoryRoute ||
            destination?.route == CityDestinations.recommendationRoute

        else -> destination.isInHierarchy(route)
    }
}

private fun NavDestination?.isInHierarchy(route: String): Boolean {
    return this?.hierarchy?.any { it.route == route } == true
}

@Composable
fun screenTitle(
    categoryId: String?,
    recommendationId: String?,
    destination: NavDestination?
): String {
    return when (destination?.route) {
        TopLevelDestination.Home.route -> stringResource(R.string.nav_home)
        TopLevelDestination.Categories.route -> stringResource(R.string.nav_categories)
        TopLevelDestination.About.route -> stringResource(R.string.nav_about)
        TopLevelDestination.Settings.route -> stringResource(R.string.nav_settings)
        CityDestinations.categoryRoute -> {
            val category = categoryId?.let(KaliningradCityData::categoryById)
            if (category != null) {
                stringResource(category.titleRes)
            } else {
                stringResource(R.string.nav_categories)
            }
        }

        CityDestinations.recommendationRoute -> {
            val recommendation = if (categoryId != null && recommendationId != null) {
                KaliningradCityData.recommendationById(categoryId, recommendationId)
            } else {
                null
            }
            if (recommendation != null) {
                stringResource(recommendation.titleRes)
            } else {
                stringResource(R.string.detail_title_fallback)
            }
        }

        else -> stringResource(R.string.app_name)
    }
}
