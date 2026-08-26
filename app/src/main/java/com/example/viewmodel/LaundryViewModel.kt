package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LaundryRepository
import com.example.model.LaundryOrder
import com.example.model.LaundryService
import com.example.model.OrderItem
import com.example.model.OrderStatus
import com.example.model.ServiceCategory
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")
    object Orders : Screen("orders")
    object Services : Screen("services")
    object Profile : Screen("profile")
    data class OrderDetail(val orderId: String) : Screen("order_detail/$orderId")
}

data class CartItem(
    val service: LaundryService,
    val quantity: Double
)

data class UiNotification(
    val message: String,
    val isSuccess: Boolean = true
)

class LaundryViewModel(
    private val repository: LaundryRepository = LaundryRepository()
) : ViewModel() {

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Home)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(true)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ServiceCategory.ALL)
    val selectedCategory: StateFlow<ServiceCategory> = _selectedCategory.asStateFlow()

    private val _selectedOrderId = MutableStateFlow<String?>(null)
    val selectedOrderId: StateFlow<String?> = _selectedOrderId.asStateFlow()

    // Cart / Schedule Pickup Draft State
    private val _cartItems = MutableStateFlow<Map<String, CartItem>>(emptyMap())
    val cartItems: StateFlow<Map<String, CartItem>> = _cartItems.asStateFlow()

    private val _pickupDate = MutableStateFlow("Today")
    val pickupDate: StateFlow<String> = _pickupDate.asStateFlow()

    private val _pickupTimeSlot = MutableStateFlow("14:00 - 17:00")
    val pickupTimeSlot: StateFlow<String> = _pickupTimeSlot.asStateFlow()

    private val _deliverySpeed = MutableStateFlow("Standard (24h)")
    val deliverySpeed: StateFlow<String> = _deliverySpeed.asStateFlow()

    private val _specialNotes = MutableStateFlow("")
    val specialNotes: StateFlow<String> = _specialNotes.asStateFlow()

    private val _isScheduleSheetOpen = MutableStateFlow(false)
    val isScheduleSheetOpen: StateFlow<Boolean> = _isScheduleSheetOpen.asStateFlow()

    private val _notification = MutableStateFlow<UiNotification?>(null)
    val notification: StateFlow<UiNotification?> = _notification.asStateFlow()

    val userProfile: StateFlow<UserProfile> = repository.userProfile
    val allOrders: StateFlow<List<LaundryOrder>> = repository.orders

    // Filtered services based on search query and category
    val filteredServices: StateFlow<List<LaundryService>> = combine(
        repository.services,
        _selectedCategory,
        _searchQuery
    ) { services, category, query ->
        services.filter { service ->
            val matchesCategory = when (category) {
                ServiceCategory.ALL -> true
                ServiceCategory.WASH_AND_FOLD -> service.category == ServiceCategory.WASH_AND_FOLD
                ServiceCategory.DRY_CLEANING -> service.category == ServiceCategory.DRY_CLEANING
                ServiceCategory.IRONING -> service.category == ServiceCategory.IRONING
                ServiceCategory.EXPRESS -> service.isExpress || service.category == ServiceCategory.EXPRESS
            }
            val matchesQuery = query.isBlank() ||
                    service.name.contains(query, ignoreCase = true) ||
                    service.description.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeOrder: StateFlow<LaundryOrder?> = repository.orders.combine(_selectedOrderId) { orders, _ ->
        orders.firstOrNull { it.status != OrderStatus.DELIVERED } ?: orders.firstOrNull()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedCategory(category: ServiceCategory) {
        _selectedCategory.value = category
    }

    fun selectOrderForDetail(orderId: String) {
        _selectedOrderId.value = orderId
        _currentScreen.value = Screen.OrderDetail(orderId)
    }

    fun openScheduleSheet(preselectedService: LaundryService? = null) {
        if (preselectedService != null) {
            addToCart(preselectedService, 1.0)
        } else if (_cartItems.value.isEmpty()) {
            // Default to Wash & Fold if empty
            val washFold = repository.services.value.firstOrNull()
            if (washFold != null) {
                addToCart(washFold, 3.0)
            }
        }
        _isScheduleSheetOpen.value = true
    }

    fun closeScheduleSheet() {
        _isScheduleSheetOpen.value = false
    }

    fun addToCart(service: LaundryService, quantityToAdd: Double = 1.0) {
        val current = _cartItems.value.toMutableMap()
        val existing = current[service.id]
        if (existing != null) {
            current[service.id] = existing.copy(quantity = existing.quantity + quantityToAdd)
        } else {
            current[service.id] = CartItem(service, quantityToAdd)
        }
        _cartItems.value = current
        _notification.value = UiNotification("Added ${service.name} to pickup bag")
    }

    fun updateCartItemQuantity(serviceId: String, newQuantity: Double) {
        val current = _cartItems.value.toMutableMap()
        if (newQuantity <= 0) {
            current.remove(serviceId)
        } else {
            current[serviceId]?.let {
                current[serviceId] = it.copy(quantity = newQuantity)
            }
        }
        _cartItems.value = current
    }

    fun setPickupDate(date: String) {
        _pickupDate.value = date
    }

    fun setPickupTimeSlot(slot: String) {
        _pickupTimeSlot.value = slot
    }

    fun setDeliverySpeed(speed: String) {
        _deliverySpeed.value = speed
    }

    fun setSpecialNotes(notes: String) {
        _specialNotes.value = notes
    }

    fun submitOrder(customAddress: String = "") {
        val itemsList = _cartItems.value.values.map {
            OrderItem(it.service, it.quantity)
        }
        if (itemsList.isEmpty()) {
            _notification.value = UiNotification("Please add at least one laundry service", false)
            return
        }

        val placed = repository.placeOrder(
            items = itemsList,
            pickupDate = _pickupDate.value,
            pickupTimeSlot = _pickupTimeSlot.value,
            specialInstructions = _specialNotes.value,
            address = customAddress.ifBlank { userProfile.value.primaryAddress },
            bagCount = _cartItems.value.size.coerceAtLeast(1)
        )

        _cartItems.value = emptyMap()
        _isScheduleSheetOpen.value = false
        _selectedOrderId.value = placed.id
        _notification.value = UiNotification("Pickup Scheduled Successfully! Order ${placed.orderNumber}")
        _currentScreen.value = Screen.OrderDetail(placed.id)
    }

    fun advanceOrderStatus(orderId: String) {
        val order = repository.orders.value.firstOrNull { it.id == orderId } ?: return
        val nextStatus = when (order.status) {
            OrderStatus.PICKUP_SCHEDULED -> OrderStatus.PICKED_UP
            OrderStatus.PICKED_UP -> OrderStatus.WASHING
            OrderStatus.WASHING -> OrderStatus.IRONING
            OrderStatus.IRONING -> OrderStatus.OUT_FOR_DELIVERY
            OrderStatus.OUT_FOR_DELIVERY -> OrderStatus.DELIVERED
            OrderStatus.DELIVERED -> OrderStatus.PICKUP_SCHEDULED
        }
        repository.updateOrderStatus(orderId, nextStatus)
        _notification.value = UiNotification("Status updated to ${nextStatus.displayName}")
    }

    fun clearNotification() {
        _notification.value = null
    }

    fun login(email: String) {
        _isLoggedIn.value = true
        _notification.value = UiNotification("Welcome back, Alex!")
        _currentScreen.value = Screen.Home
    }

    fun logout() {
        _isLoggedIn.value = false
        _currentScreen.value = Screen.Login
    }

    fun updateAddress(address: String) {
        repository.updateUserAddress(address)
        _notification.value = UiNotification("Primary address updated")
    }

    fun updatePreferences(detergent: String, waterTemp: String, softener: Boolean, folding: String) {
        repository.updatePreferences(detergent, waterTemp, softener, folding)
        _notification.value = UiNotification("Laundry preferences saved")
    }
}
