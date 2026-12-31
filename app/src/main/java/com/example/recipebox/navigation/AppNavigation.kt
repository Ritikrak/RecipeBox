package com.example.recipebox.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.recipebox.auth.AuthUser
import com.example.recipebox.model.Recipe
import com.example.recipebox.ui.screens.auth.AuthScreen
import com.example.recipebox.ui.screens.auth.EmailVerificationScreen
import com.example.recipebox.ui.screens.detail.RecipeDetailScreen
import com.example.recipebox.ui.screens.favourites.FavouriteScreen
import com.example.recipebox.ui.screens.home.HomeScreen
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach
import com.example.recipebox.viewmodel.AuthViewModel
import com.example.recipebox.viewmodel.RecipeViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AppNavigation(
    viewModel: RecipeViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel(),
) {
    val authState by authViewModel.uiState.collectAsState()

    when {
        authState.isCheckingSession -> {
            DetailPaneLoading(message = "Checking your session...")
            return
        }
        authState.currentUser == null -> {
            AuthScreen(
                state = authState,
                onDisplayNameChange = authViewModel::onDisplayNameChange,
                onEmailChange = authViewModel::onEmailChange,
                onPasswordChange = authViewModel::onPasswordChange,
                onConfirmPasswordChange = authViewModel::onConfirmPasswordChange,
                onModeChange = authViewModel::switchMode,
                onLoginClick = authViewModel::login,
                onRegisterClick = authViewModel::register,
                onResetPasswordClick = authViewModel::sendPasswordReset,
            )
            return
        }
        authState.currentUser?.isEmailVerified == false -> {
            EmailVerificationScreen(
                user = authState.currentUser!!,
                isCheckingVerification = authState.isCheckingVerification,
                isResendingVerification = authState.isResendingVerification,
                errorMessage = authState.errorMessage,
                infoMessage = authState.infoMessage,
                onCheckVerifiedClick = authViewModel::checkEmailVerified,
                onResendClick = authViewModel::resendVerificationEmail,
                onLogoutClick = authViewModel::logout,
            )
            return
        }
    }

    val currentUser = authState.currentUser ?: return
    val state by viewModel.uiState.collectAsState()
    val backStack = rememberNavBackStack(RecipeNavKey.Home)
    val selectedDetailRoute = backStack.lastOrNull() as? RecipeNavKey.Detail
    val activeTab = backStack.lastOrNull { it !is RecipeNavKey.Detail } ?: RecipeNavKey.Home
    val selectedRecipe = selectedDetailRoute?.let { detail ->
        state.recipes.firstOrNull { it.id == detail.recipeId }
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    var showLogoutDialog by remember { mutableStateOf(false) }

    val openDrawer: () -> Unit = {
        coroutineScope.launch { drawerState.open() }
    }
    val closeDrawer: () -> Unit = {
        coroutineScope.launch { drawerState.close() }
    }

    val windowAdaptiveInfo = currentWindowAdaptiveInfoV2()
    val directive = remember(windowAdaptiveInfo) {
        calculatePaneScaffoldDirective(windowAdaptiveInfo)
            .copy(horizontalPartitionSpacerSize = 0.dp)
    }
    val isDualPane = directive.maxHorizontalPartitions > 1
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>(
        directive = directive,
        shouldHandleSinglePaneLayout = true,
    )

    val navigateBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    val openRecipe: (Recipe) -> Unit = { recipe ->
        val detailKey = RecipeNavKey.Detail(recipe.id)
        if (backStack.lastOrNull() != detailKey) {
            if (backStack.lastOrNull() is RecipeNavKey.Detail) {
                backStack.removeLastOrNull()
            }
            backStack.add(detailKey)
        }
    }

    val navigateToHome: () -> Unit = {
        while ((backStack.size > 1) && (backStack.lastOrNull() !is RecipeNavKey.Home)) {
            backStack.removeLastOrNull()
        }
        if (backStack.lastOrNull() !is RecipeNavKey.Home) {
            backStack.add(RecipeNavKey.Home)
        }
    }

    val navigateToFavourites: () -> Unit = {
        if (backStack.lastOrNull() !is RecipeNavKey.Favourites) {
            while (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
            if (backStack.lastOrNull() !is RecipeNavKey.Favourites) {
                backStack.add(RecipeNavKey.Favourites)
            }
        }
    }

    val entries = entryProvider<NavKey> {
        entry<RecipeNavKey.Home>(
            metadata = ListDetailSceneStrategy.listPane(
                detailPlaceholder = {
                    RecipeDetailPlaceholder()
                },
            ),
        ) {
            HomeScreen(
                isLoading = state.isLoading,
                recipes = state.visibleRecipes,
                categories = state.categories,
                query = state.searchQuery,
                selectedCategory = state.selectedCategory,
                selectedRecipeId = selectedDetailRoute?.recipeId,
                favouriteIds = state.favouriteIds,
                onQueryChange = viewModel::setSearchQuery,
                onCategoryClick = viewModel::selectCategory,
                onRecipeClick = openRecipe,
                onFavouriteClick = viewModel::toggleFavourite,
                errorMessage = state.errorMessage,
                onRetryClick = viewModel::retry,
                onClearFiltersClick = {
                    viewModel.setSearchQuery("")
                    viewModel.selectCategory("All")
                },
            )
        }

        entry<RecipeNavKey.Favourites>(
            metadata = ListDetailSceneStrategy.listPane(
                detailPlaceholder = {
                    RecipeDetailPlaceholder()
                },
            ),
        ) {
            FavouriteScreen(
                recipes = state.favouriteRecipes,
                favouriteIds = state.favouriteIds,
                selectedRecipeId = selectedDetailRoute?.recipeId,
                onRecipeClick = openRecipe,
                onFavouriteClick = viewModel::toggleFavourite,
            )
        }

        entry<RecipeNavKey.Detail>(
            metadata = ListDetailSceneStrategy.detailPane(),
        ) { route ->
            val recipe = state.recipes.firstOrNull { it.id == route.recipeId }
            when {
                state.isLoading -> DetailPaneLoading()
                state.errorMessage != null -> DetailPaneMessage(
                    icon = Icons.Filled.ErrorOutline,
                    title = "Couldn't load recipe",
                    message = state.errorMessage ?: "Please try again.",
                    actionLabel = "Try again",
                    onActionClick = viewModel::retry,
                )
                recipe != null -> RecipeDetailScreen(
                    recipe = recipe,
                    isFavourite = recipe.id in state.favouriteIds,
                    onFavouriteClick = { viewModel.toggleFavourite(recipe.id) },
                    isLoading = false,
                    errorMessage = null,
                    onRetryClick = viewModel::retry,
                )
                else -> DetailPaneMessage(
                    icon = Icons.Filled.ErrorOutline,
                    title = "Recipe not found",
                    message = "The selected recipe is no longer available.",
                    actionLabel = "Close",
                    onActionClick = navigateBack,
                )
            }
        }
    }

    val navDisplayContent: @Composable (Modifier) -> Unit = { displayModifier ->
        NavDisplay(
            backStack = backStack,
            onBack = navigateBack,
            entryProvider = entries,
            sceneStrategies = listOf(listDetailStrategy),
            modifier = displayModifier,
        )
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            containerColor = Color.White,
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Logout,
                    contentDescription = null,
                    tint = RecipeAccent,
                )
            },
            title = {
                Text(
                    text = "Sign out?",
                    color = RecipeInk,
                    fontWeight = FontWeight.Bold,
                )
            },
            text = {
                Text(
                    text = "You'll need to sign in again with ${currentUser.email ?: "your email"} to access RecipeBox.",
                    color = RecipeMutedInk,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        authViewModel.logout()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RecipeAccent,
                        contentColor = Color.White,
                    ),
                ) {
                    Text("Sign out")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false },
                    colors = ButtonDefaults.textButtonColors(contentColor = RecipeInk),
                ) {
                    Text("Cancel")
                }
            },
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ProfileSidebarContent(
                user = currentUser,
                activeTab = activeTab,
                favouriteCount = state.favouriteIds.size,
                onHomeClick = {
                    closeDrawer()
                    navigateToHome()
                },
                onFavouritesClick = {
                    closeDrawer()
                    navigateToFavourites()
                },
                onLogoutClick = {
                    closeDrawer()
                    showLogoutDialog = true
                },
            )
        },
    ) {
        if (isDualPane) {
            Scaffold(
                containerColor = RecipeCanvas,
                contentWindowInsets = WindowInsets.safeDrawing,
            ) { padding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                ) {
                    RecipeNavigationRail(
                        user = currentUser,
                        activeTab = activeTab,
                        onProfileClick = openDrawer,
                        onHomeClick = navigateToHome,
                        onFavouritesClick = navigateToFavourites,
                    )
                    VerticalDivider(color = RecipePeach)
                    navDisplayContent(
                        Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    )
                }
            }
        } else {
            Scaffold(
                containerColor = RecipeCanvas,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = when {
                                    selectedDetailRoute != null -> selectedRecipe?.title ?: "Recipe"
                                    activeTab is RecipeNavKey.Favourites -> "My favourites"
                                    else -> "RecipeBox"
                                },
                                color = RecipeInk,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                        navigationIcon = {
                            if (selectedDetailRoute != null) {
                                IconButton(onClick = navigateBack) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back",
                                        tint = RecipeInk,
                                    )
                                }
                            } else {
                                IconButton(onClick = openDrawer) {
                                    Icon(
                                        imageVector = Icons.Filled.Menu,
                                        contentDescription = "Open profile menu",
                                        tint = RecipeInk,
                                    )
                                }
                            }
                        },
                        actions = {
                            UserAvatarButton(
                                user = currentUser,
                                onClick = openDrawer,
                                modifier = Modifier.padding(end = 8.dp),
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = RecipeCanvas,
                            titleContentColor = RecipeInk,
                            navigationIconContentColor = RecipeInk,
                        ),
                    )
                },
                bottomBar = {
                    if (selectedDetailRoute == null) {
                        RecipeNavigationBar(
                            activeTab = activeTab,
                            onHomeClick = navigateToHome,
                            onFavouritesClick = navigateToFavourites,
                        )
                    }
                },
            ) { padding ->
                navDisplayContent(
                    Modifier
                        .fillMaxSize()
                        .padding(padding),
                )
            }
        }
    }
}

@Composable
private fun ProfileSidebarContent(
    user: AuthUser,
    activeTab: NavKey,
    favouriteCount: Int,
    onHomeClick: () -> Unit,
    onFavouritesClick: () -> Unit,
    onLogoutClick: () -> Unit,
) {
    val displayName = user.displayName
        ?: user.email?.substringBefore('@')?.replaceFirstChar { it.uppercase() }
        ?: "Baker"
    val itemColors = NavigationDrawerItemDefaults.colors(
        selectedContainerColor = RecipePeach,
        selectedIconColor = RecipeAccent,
        selectedTextColor = RecipeInk,
        unselectedIconColor = RecipeMutedInk,
        unselectedTextColor = RecipeInk,
    )

    ModalDrawerSheet(
        drawerContainerColor = Color.White,
        drawerContentColor = RecipeInk,
        modifier = Modifier.widthIn(max = 312.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 16.dp, vertical = 20.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = RecipeCanvas,
                border = BorderStroke(1.dp, RecipePeach),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        UserAvatarCircle(user = user, size = 50.dp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = displayName,
                                color = RecipeInk,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = user.email ?: "No email",
                                color = RecipeMutedInk,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    if (user.isEmailVerified) {
                        Surface(
                            shape = CircleShape,
                            color = RecipePeach,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Verified,
                                    contentDescription = null,
                                    tint = RecipeInk,
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = "Email verified",
                                    color = RecipeInk,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            NavigationDrawerItem(
                label = { Text("Home") },
                selected = activeTab is RecipeNavKey.Home,
                onClick = onHomeClick,
                icon = {
                    Icon(
                        imageVector = if (activeTab is RecipeNavKey.Home) {
                            Icons.Filled.Home
                        } else {
                            Icons.Outlined.Home
                        },
                        contentDescription = null,
                    )
                },
                colors = itemColors,
            )
            Spacer(modifier = Modifier.height(4.dp))
            NavigationDrawerItem(
                label = { Text("Favourites") },
                selected = activeTab is RecipeNavKey.Favourites,
                onClick = onFavouritesClick,
                icon = {
                    Icon(
                        imageVector = if (activeTab is RecipeNavKey.Favourites) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = null,
                    )
                },
                badge = if (favouriteCount > 0) {
                    {
                        Text(
                            text = favouriteCount.toString(),
                            color = RecipeInk,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                } else {
                    null
                },
                colors = itemColors,
            )

            Spacer(modifier = Modifier.weight(1f))

            HorizontalDivider(color = RecipePeach)
            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = RecipeCanvas,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onLogoutClick),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = null,
                        tint = RecipeAccent,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = "Sign out",
                        color = RecipeAccent,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

@Composable
private fun UserAvatarButton(
    user: AuthUser,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(onClick = onClick, modifier = modifier) {
        UserAvatarCircle(user = user, size = 34.dp)
    }
}

@Composable
private fun UserAvatarCircle(
    user: AuthUser,
    size: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier,
) {
    val initial = (user.displayName ?: user.email ?: "R")
        .trim()
        .firstOrNull()
        ?.uppercase()
        ?: "R"

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(RecipeAccent),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initial,
            color = Color.White,
            style = if (size >= 44.dp) {
                MaterialTheme.typography.titleLarge
            } else {
                MaterialTheme.typography.labelLarge
            },
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun RecipeNavigationBar(
    activeTab: NavKey,
    onHomeClick: () -> Unit,
    onFavouritesClick: () -> Unit,
) {
    Column {
        HorizontalDivider(color = RecipePeach)
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 0.dp,
        ) {
            val isHomeSelected = activeTab is RecipeNavKey.Home
            val isFavouritesSelected = activeTab is RecipeNavKey.Favourites
            val itemColors = NavigationBarItemDefaults.colors(
                selectedIconColor = RecipeAccent,
                selectedTextColor = RecipeInk,
                indicatorColor = RecipePeach,
                unselectedIconColor = RecipeMutedInk,
                unselectedTextColor = RecipeMutedInk,
            )

            NavigationBarItem(
                selected = isHomeSelected,
                onClick = onHomeClick,
                icon = {
                    Icon(
                        imageVector = if (isHomeSelected) Icons.Filled.Home else Icons.Outlined.Home,
                        contentDescription = null,
                    )
                },
                label = { Text("Home") },
                colors = itemColors,
            )
            NavigationBarItem(
                selected = isFavouritesSelected,
                onClick = onFavouritesClick,
                icon = {
                    Icon(
                        imageVector = if (isFavouritesSelected) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = null,
                    )
                },
                label = { Text("Favourites") },
                colors = itemColors,
            )
        }
    }
}

@Composable
private fun RecipeNavigationRail(
    user: AuthUser,
    activeTab: NavKey,
    onProfileClick: () -> Unit,
    onHomeClick: () -> Unit,
    onFavouritesClick: () -> Unit,
) {
    NavigationRail(
        containerColor = Color.White,
        header = {
            UserAvatarButton(
                user = user,
                onClick = onProfileClick,
                modifier = Modifier.padding(top = 12.dp, bottom = 8.dp),
            )
        },
    ) {
        val isHomeSelected = activeTab is RecipeNavKey.Home
        val isFavouritesSelected = activeTab is RecipeNavKey.Favourites
        val itemColors = NavigationRailItemDefaults.colors(
            selectedIconColor = RecipeAccent,
            selectedTextColor = RecipeInk,
            indicatorColor = RecipePeach,
            unselectedIconColor = RecipeMutedInk,
            unselectedTextColor = RecipeMutedInk,
        )

        Spacer(modifier = Modifier.height(8.dp))
        NavigationRailItem(
            selected = isHomeSelected,
            onClick = onHomeClick,
            icon = {
                Icon(
                    imageVector = if (isHomeSelected) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = null,
                )
            },
            label = { Text("Home") },
            colors = itemColors,
        )
        NavigationRailItem(
            selected = isFavouritesSelected,
            onClick = onFavouritesClick,
            icon = {
                Icon(
                    imageVector = if (isFavouritesSelected) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Outlined.FavoriteBorder
                    },
                    contentDescription = null,
                )
            },
            label = { Text("Favourites") },
            colors = itemColors,
        )
    }
}

@Composable
private fun RecipeDetailPlaceholder(
    modifier: Modifier = Modifier,
) {
    DetailPaneMessage(
        icon = Icons.Filled.BakeryDining,
        title = "Choose a dessert",
        message = "Select a recipe from the list to explore its ingredients and step-by-step method.",
        actionLabel = null,
        onActionClick = null,
        modifier = modifier,
    )
}

@Composable
private fun DetailPaneLoading(
    message: String = "Loading recipe...",
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            CircularProgressIndicator(
                color = RecipeAccent,
                trackColor = RecipePeach,
            )
            Text(
                text = message,
                color = RecipeInk.copy(alpha = 0.78f),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
private fun DetailPaneMessage(
    icon: ImageVector,
    title: String,
    message: String,
    actionLabel: String?,
    onActionClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            border = BorderStroke(1.dp, RecipePeach),
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(RecipePeach),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = RecipeInk,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Text(
                    text = title,
                    color = RecipeInk,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = message,
                    color = RecipeMutedInk,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                if (actionLabel != null && onActionClick != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = onActionClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RecipeAccent,
                            contentColor = Color.White,
                        ),
                    ) {
                        Text(actionLabel)
                    }
                }
            }
        }
    }
}
