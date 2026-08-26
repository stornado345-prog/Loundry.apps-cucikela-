package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.LaundryBottomNavBar
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.OrderDetailScreen
import com.example.ui.screens.OrdersScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SchedulePickupSheet
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.LaundryProTheme
import com.example.viewmodel.LaundryViewModel
import com.example.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaundryProTheme {
                LaundryProApp()
            }
        }
    }
}

@Composable
fun LaundryProApp(
    viewModel: LaundryViewModel = viewModel()
) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val userProfile by viewModel.userProfile.collectAsState()
    val activeOrder by viewModel.activeOrder.collectAsState()
    val allOrders by viewModel.allOrders.collectAsState()
    val filteredServices by viewModel.filteredServices.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val isScheduleSheetOpen by viewModel.isScheduleSheetOpen.collectAsState()
    val pickupDate by viewModel.pickupDate.collectAsState()
    val pickupTimeSlot by viewModel.pickupTimeSlot.collectAsState()
    val deliverySpeed by viewModel.deliverySpeed.collectAsState()
    val specialNotes by viewModel.specialNotes.collectAsState()
    val notification by viewModel.notification.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    // Handle Toast / SnackBar notifications
    LaunchedEffect(notification) {
        notification?.let {
            snackbarHostState.showSnackbar(it.message)
            viewModel.clearNotification()
        }
    }

    // Handle Hardware / System Back Button
    BackHandler(enabled = currentScreen !is Screen.Home && currentScreen !is Screen.Login && currentScreen !is Screen.Onboarding) {
        viewModel.navigateTo(Screen.Home)
    }

    val showBottomBar = currentScreen is Screen.Home ||
            currentScreen is Screen.Orders ||
            currentScreen is Screen.Services ||
            currentScreen is Screen.Profile

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                LaundryBottomNavBar(
                    currentScreen = currentScreen,
                    onTabSelected = { screen ->
                        viewModel.navigateTo(screen)
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "screen_transition"
            ) { screen ->
                when (screen) {
                    is Screen.Onboarding -> {
                        OnboardingScreen(
                            onFinish = {
                                viewModel.navigateTo(Screen.Home)
                            }
                        )
                    }

                    is Screen.Login -> {
                        LoginScreen(
                            onLoginSuccess = { email ->
                                viewModel.login(email)
                            },
                            onHelpClick = {
                                viewModel.navigateTo(Screen.Onboarding)
                            }
                        )
                    }

                    is Screen.Home -> {
                        HomeScreen(
                            userProfile = userProfile,
                            activeOrder = activeOrder,
                            popularServices = filteredServices.take(4),
                            onSchedulePickupClick = {
                                viewModel.openScheduleSheet()
                            },
                            onNewOrderClick = {
                                viewModel.navigateTo(Screen.Services)
                            },
                            onTrackClick = { orderId ->
                                viewModel.selectOrderForDetail(orderId)
                            },
                            onHistoryClick = {
                                viewModel.navigateTo(Screen.Orders)
                            },
                            onServicesClick = {
                                viewModel.navigateTo(Screen.Services)
                            },
                            onServiceSelected = { service ->
                                viewModel.openScheduleSheet(service)
                            },
                            onProfileClick = {
                                viewModel.navigateTo(Screen.Profile)
                            },
                            onNotificationClick = {
                                viewModel.navigateTo(Screen.Orders)
                            }
                        )
                    }

                    is Screen.Services -> {
                        ServicesScreen(
                            services = filteredServices,
                            selectedCategory = selectedCategory,
                            searchQuery = searchQuery,
                            cartItems = cartItems,
                            onCategorySelected = { category ->
                                viewModel.setSelectedCategory(category)
                            },
                            onSearchQueryChange = { query ->
                                viewModel.setSearchQuery(query)
                            },
                            onAddService = { service ->
                                viewModel.addToCart(service, 1.0)
                            },
                            onServiceClick = { service ->
                                viewModel.openScheduleSheet(service)
                            },
                            onViewCartClick = {
                                viewModel.openScheduleSheet()
                            },
                            onNotificationClick = {
                                viewModel.navigateTo(Screen.Orders)
                            }
                        )
                    }

                    is Screen.Orders -> {
                        OrdersScreen(
                            orders = allOrders,
                            onOrderClick = { orderId ->
                                viewModel.selectOrderForDetail(orderId)
                            },
                            onScheduleNewOrder = {
                                viewModel.openScheduleSheet()
                            },
                            onNotificationClick = {
                                viewModel.navigateTo(Screen.Orders)
                            }
                        )
                    }

                    is Screen.Profile -> {
                        ProfileScreen(
                            userProfile = userProfile,
                            onLogoutClick = {
                                viewModel.logout()
                            },
                            onSavePreferences = { detergent, temp, softener, folding ->
                                viewModel.updatePreferences(detergent, temp, softener, folding)
                            },
                            onUpdateAddress = { newAddress ->
                                viewModel.updateAddress(newAddress)
                            },
                            onNotificationClick = {
                                viewModel.navigateTo(Screen.Orders)
                            }
                        )
                    }

                    is Screen.OrderDetail -> {
                        val order = allOrders.firstOrNull { it.id == screen.orderId } ?: activeOrder
                        OrderDetailScreen(
                            order = order,
                            onBackClick = {
                                viewModel.navigateTo(Screen.Orders)
                            },
                            onSimulateNextStep = { orderId ->
                                viewModel.advanceOrderStatus(orderId)
                            }
                        )
                    }
                }
            }
        }
    }

    // Schedule Pickup Modal Sheet
    if (isScheduleSheetOpen) {
        SchedulePickupSheet(
            cartItems = cartItems,
            pickupDate = pickupDate,
            pickupTimeSlot = pickupTimeSlot,
            deliverySpeed = deliverySpeed,
            specialNotes = specialNotes,
            userAddress = userProfile.primaryAddress,
            onDismiss = {
                viewModel.closeScheduleSheet()
            },
            onQuantityChange = { serviceId, qty ->
                viewModel.updateCartItemQuantity(serviceId, qty)
            },
            onDateSelected = { date ->
                viewModel.setPickupDate(date)
            },
            onTimeSlotSelected = { slot ->
                viewModel.setPickupTimeSlot(slot)
            },
            onDeliverySpeedSelected = { speed ->
                viewModel.setDeliverySpeed(speed)
            },
            onNotesChange = { notes ->
                viewModel.setSpecialNotes(notes)
            },
            onSubmitOrder = { customAddress ->
                viewModel.submitOrder(customAddress)
            }
        )
    }
}
