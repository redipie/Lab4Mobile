package com.example.lab4mobile.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lab4mobile.R
import com.example.lab4mobile.ui.components.DrawerSheet
import com.example.lab4mobile.ui.components.iconFor
import com.example.lab4mobile.ui.navigation.CityDestinations
import com.example.lab4mobile.ui.navigation.CityNavHost
import com.example.lab4mobile.ui.navigation.mainDestinations
import com.example.lab4mobile.ui.navigation.navigateToTopLevel
import com.example.lab4mobile.ui.navigation.screenTitle
import com.example.lab4mobile.ui.navigation.isSelectedTopLevelDestination
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun CityApp(
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val isPermanentDrawer = booleanResource(R.bool.use_permanent_drawer)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var wasDrawerOpen by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(isPermanentDrawer, wasDrawerOpen) {
        if (!isPermanentDrawer) {
            if (wasDrawerOpen) {
                drawerState.open()
            } else {
                drawerState.close()
            }
        }
    }

    LaunchedEffect(drawerState, isPermanentDrawer) {
        if (!isPermanentDrawer) {
            snapshotFlow { drawerState.currentValue }.collectLatest { value ->
                wasDrawerOpen = value == DrawerValue.Open
            }
        }
    }

    if (!isPermanentDrawer && drawerState.isOpen) {
        BackHandler {
            scope.launch { drawerState.close() }
        }
    }

    val drawerContent: @Composable () -> Unit = {
        DrawerSheet(
            currentRoute = backStackEntry?.destination?.route,
            onTopLevelClick = { destination ->
                navController.navigateToTopLevel(destination.route)
                if (!isPermanentDrawer) {
                    scope.launch { drawerState.close() }
                }
            },
            onCategoryClick = { category ->
                navController.navigate(CityDestinations.category(category.id))
                if (!isPermanentDrawer) {
                    scope.launch { drawerState.close() }
                }
            }
        )
    }

    if (isPermanentDrawer) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(modifier = Modifier.width(320.dp)) {
                    drawerContent()
                }
            }
        ) {
            CityScaffold(
                navController = navController,
                showDrawerButton = false,
                onDrawerClick = {},
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange
            )
        }
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    drawerContent()
                }
            }
        ) {
            CityScaffold(
                navController = navController,
                showDrawerButton = true,
                onDrawerClick = {
                    scope.launch { drawerState.open() }
                },
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CityScaffold(
    navController: NavHostController,
    showDrawerButton: Boolean,
    onDrawerClick: () -> Unit,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination
    val title = screenTitle(
        categoryId = backStackEntry?.arguments?.getString(CityDestinations.categoryIdArg),
        recommendationId = backStackEntry?.arguments?.getString(CityDestinations.recommendationIdArg),
        destination = destination
    )
    val showsBackButton = destination?.route == CityDestinations.recommendationRoute
    val showBottomBar = destination?.route != CityDestinations.recommendationRoute

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title) },
                navigationIcon = {
                    when {
                        showsBackButton -> {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = stringResource(R.string.action_back)
                                )
                            }
                        }

                        showDrawerButton -> {
                            IconButton(onClick = onDrawerClick) {
                                Icon(
                                    imageVector = Icons.Filled.Menu,
                                    contentDescription = stringResource(R.string.action_open_drawer)
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    mainDestinations.forEach { destinationItem ->
                        NavigationBarItem(
                            selected = isSelectedTopLevelDestination(destination, destinationItem.route),
                            onClick = { navController.navigateToTopLevel(destinationItem.route) },
                            icon = {
                                Icon(
                                    imageVector = iconFor(destinationItem.icon),
                                    contentDescription = stringResource(destinationItem.labelRes)
                                )
                            },
                            label = { Text(text = stringResource(destinationItem.labelRes)) }
                        )
                    }
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        CityNavHost(
            navController = navController,
            innerPadding = innerPadding,
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange
        )
    }
}
