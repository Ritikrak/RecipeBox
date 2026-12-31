package com.example.recipebox.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun rememberAdaptiveRecipeSceneStrategy() =
    rememberListDetailSceneStrategy<NavKey>(shouldHandleSinglePaneLayout = true)

fun <T : NavKey> adaptiveEntryProvider(builder: androidx.navigation3.runtime.EntryProviderScope<T>.() -> Unit) =
    entryProvider(builder = builder)

