package com.ahmed.todo_app.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.ahmed.todo_app.presentation.components.CustomBottomBar
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic


@Serializable
sealed interface Screen : NavKey {
    @Serializable
    data object Home : Screen

    @Serializable
    data object AddNote : Screen

    @Serializable
    data object Trash : Screen
}

private val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(Screen.Home::class, Screen.Home.serializer())
            subclass(Screen.AddNote::class, Screen.AddNote.serializer())
            subclass(Screen.Trash::class, Screen.Trash.serializer())
        }
    }
}

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(navConfig, Screen.Home)
    val currentScreen  = backStack.lastOrNull()

    Scaffold(
        // 4. تصميم بدائي للـ Bottom Navigation Bar
        bottomBar = {
            // 1. الشرط ده بيخفي الشريط السفلي تلقائياً أول ما تدخل شاشة AddNote
            if (currentScreen is Screen.Home || currentScreen is Screen.Trash) {
                CustomBottomBar(
                    currentScreen = currentScreen,
                    onHomeClick = {
                        if (currentScreen !is Screen.Home) {
                            backStack.removeAll { it !is Screen.Home }
                        }
                    },
                    onTrashClick = {
                        if (currentScreen !is Screen.Trash) {
                            backStack.removeAll { it !is Screen.Home }
                            backStack.add(Screen.Trash)
                        }
                    },
                    onAddClick = {
                        backStack.add(Screen.AddNote) // لو عامل AddNote كـ data class اكتبها Screen.AddNote()
                    }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Screen.Home> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("شاشة المهام الرئيسية (Home)")
                    }
                }

                entry<Screen.AddNote> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Add Note Here")
                    }
                }

                entry<Screen.Trash> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("شاشة المحذوفات (Trash)")
                    }
                }
            }
        )
    }
}