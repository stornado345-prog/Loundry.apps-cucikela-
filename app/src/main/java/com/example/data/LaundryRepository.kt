package com.example.data

import com.example.model.LaundryOrder
import com.example.model.LaundryService
import com.example.model.OrderItem
import com.example.model.OrderStatus
import com.example.model.ServiceCategory
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class LaundryRepository {

    private val _services = MutableStateFlow<List<LaundryService>>(emptyList())
    val services: StateFlow<List<LaundryService>> = _services.asStateFlow()

    private val _orders = MutableStateFlow<List<LaundryOrder>>(emptyList())
    val orders: StateFlow<List<LaundryOrder>> = _orders.asStateFlow()

    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        val washAndFold = LaundryService(
            id = "srv_wash_fold",
            name = "Wash & Fold",
            category = ServiceCategory.WASH_AND_FOLD,
            priceFormatted = "Rp 8.000 / Kg",
            pricePerUnit = 8000.0,
            unit = "Kg",
            durationText = "24 hours",
            description = "Standard washing, drying, and neat folding for your daily clothes.",
            iconName = "local_laundry_service",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCPJ2Xk_qtuHKZv106-vMuSsnnVXQ6Tdc_3RbOfXlS3gMpYmedcl2xe0BJ4Cx-HQlxroBtyGegdgYQBaNYw75OzaiT--M8htpylP3BtBl2zBuxFCNFPG6ndEWqHuwnPzyae-u35q6BlpatFD5bC4cEz3zzwF1xMM1KWWGDKUgOatWXb4tyuuUsa3E1NMoeZ6ycSXvOh113sV5lnuoB5emCaQHQ7bCutcVS3eovEB0uoT2JackiK9D8f",
            startingPriceText = "From Rp 8.000/Kg"
        )

        val dryCleaning = LaundryService(
            id = "srv_dry_clean",
            name = "Dry Cleaning",
            category = ServiceCategory.DRY_CLEANING,
            priceFormatted = "Rp 25.000 / Pcs",
            pricePerUnit = 25000.0,
            unit = "Pcs",
            durationText = "48 hours",
            description = "Premium care for suits, dresses, and delicate fabrics without water.",
            iconName = "dry_cleaning",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBVj4Zfm9neT0j1NENfeq7fMP-kqpbxGYTOdpTBXYnhTyJV33CbihyOUVfJJiS1-3mL-cJjz6v0EYIwLxsX8j5EiRTjyZ96WJAiIU75nc-qmQQOqq6x7X6kRLW7p1ZRVgCGAyvddJliNZlFqxWryr4HP-V6uncLzO--T0TxS8G_7Hlk-CcqdRPXhZPVdnDsAs0saUhnTk6qNHCx4Is3rIoaMM5xJkGRs_9jVWXQko2V1m92MbpDDvz0",
            startingPriceText = "From Rp 25.000/item"
        )

        val ironingOnly = LaundryService(
            id = "srv_ironing",
            name = "Ironing Only",
            category = ServiceCategory.IRONING,
            priceFormatted = "Rp 5.000 / Kg",
            pricePerUnit = 5000.0,
            unit = "Kg",
            durationText = "12 hours",
            description = "Crisp, professional ironing for already clean clothes.",
            iconName = "iron",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuAHcTqiNbyvJC96hekJs8kqASRcFvZkstG6wPBIHaSdLEr7jy-jBcbjwdlOL7fZPXuJKr41KR4bdlquUd4uOG3he66CRAL6_3ms9SRmSGMVHRB4yo6SKOOTEkamnEyr6YWN9tImFZHDgea3L7KyBio_kcM31ofAkqPOC0QdLRTJm3DGhMjA5mBbSjZ64SiL04lqPNzRPSmIPPJs36Kg8sb_1EPkoXIQZltT3S9zLEMweBZIsj_SBSHg",
            startingPriceText = "From Rp 5.000/Kg"
        )

        val expressWash = LaundryService(
            id = "srv_express",
            name = "Express Wash",
            category = ServiceCategory.EXPRESS,
            priceFormatted = "Rp 15.000 / Kg",
            pricePerUnit = 15000.0,
            unit = "Kg",
            durationText = "6 hours",
            description = "Same day service for urgent laundry needs.",
            iconName = "bolt",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCPJ2Xk_qtuHKZv106-vMuSsnnVXQ6Tdc_3RbOfXlS3gMpYmedcl2xe0BJ4Cx-HQlxroBtyGegdgYQBaNYw75OzaiT--M8htpylP3BtBl2zBuxFCNFPG6ndEWqHuwnPzyae-u35q6BlpatFD5bC4cEz3zzwF1xMM1KWWGDKUgOatWXb4tyuuUsa3E1NMoeZ6ycSXvOh113sV5lnuoB5emCaQHQ7bCutcVS3eovEB0uoT2JackiK9D8f",
            isExpress = true,
            startingPriceText = "From Rp 15.000/Kg"
        )

        val beddingLinens = LaundryService(
            id = "srv_bedding",
            name = "Bedding & Linens",
            category = ServiceCategory.WASH_AND_FOLD,
            priceFormatted = "Rp 35.000 / Set",
            pricePerUnit = 35000.0,
            unit = "Set",
            durationText = "36 hours",
            description = "Deep sanitizing wash for duvet covers, sheets, and pillowcases.",
            iconName = "bed",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCPJ2Xk_qtuHKZv106-vMuSsnnVXQ6Tdc_3RbOfXlS3gMpYmedcl2xe0BJ4Cx-HQlxroBtyGegdgYQBaNYw75OzaiT--M8htpylP3BtBl2zBuxFCNFPG6ndEWqHuwnPzyae-u35q6BlpatFD5bC4cEz3zzwF1xMM1KWWGDKUgOatWXb4tyuuUsa3E1NMoeZ6ycSXvOh113sV5lnuoB5emCaQHQ7bCutcVS3eovEB0uoT2JackiK9D8f",
            startingPriceText = "From Rp 35.000/Set"
        )

        val shoeCare = LaundryService(
            id = "srv_shoes",
            name = "Sneakers & Shoes Care",
            category = ServiceCategory.DRY_CLEANING,
            priceFormatted = "Rp 40.000 / Pair",
            pricePerUnit = 40000.0,
            unit = "Pair",
            durationText = "48 hours",
            description = "Detailed hand cleaning, deodorizing, and stain removal for footwear.",
            iconName = "footwear",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBVj4Zfm9neT0j1NENfeq7fMP-kqpbxGYTOdpTBXYnhTyJV33CbihyOUVfJJiS1-3mL-cJjz6v0EYIwLxsX8j5EiRTjyZ96WJAiIU75nc-qmQQOqq6x7X6kRLW7p1ZRVgCGAyvddJliNZlFqxWryr4HP-V6uncLzO--T0TxS8G_7Hlk-CcqdRPXhZPVdnDsAs0saUhnTk6qNHCx4Is3rIoaMM5xJkGRs_9jVWXQko2V1m92MbpDDvz0",
            startingPriceText = "From Rp 40.000/Pair"
        )

        _services.value = listOf(washAndFold, dryCleaning, ironingOnly, expressWash, beddingLinens, shoeCare)

        // Seed Active Order matching the design mockup #LP-2048
        val activeOrder1 = LaundryOrder(
            id = "ord_2048",
            orderNumber = "#LP-2048",
            items = listOf(
                OrderItem(washAndFold, 3.0)
            ),
            status = OrderStatus.WASHING,
            progress = 0.60f,
            bagCount = 3,
            summaryText = "Wash & Fold • 3 Bags",
            estimatedCompletion = "Today, 18:30",
            scheduledPickupTime = "Today, 09:15",
            pickupAddress = "452 Elm Street, Apt 3B, New York",
            deliveryAddress = "452 Elm Street, Apt 3B, New York",
            specialInstructions = "Fragrance-free detergent, please separate darks & whites.",
            totalPriceFormatted = "Rp 24.000",
            createdAtFormatted = "Today at 08:30 AM",
            driverName = "David Chen",
            driverPhone = "+1 (555) 234-5678"
        )

        val historyOrder1 = LaundryOrder(
            id = "ord_1982",
            orderNumber = "#LP-1982",
            items = listOf(
                OrderItem(dryCleaning, 2.0),
                OrderItem(ironingOnly, 4.0)
            ),
            status = OrderStatus.DELIVERED,
            progress = 1.0f,
            bagCount = 2,
            summaryText = "Dry Cleaning (2 Pcs) + Ironing (4 Kg)",
            estimatedCompletion = "Delivered on Aug 22, 16:00",
            scheduledPickupTime = "Aug 20, 10:00",
            pickupAddress = "452 Elm Street, Apt 3B, New York",
            deliveryAddress = "452 Elm Street, Apt 3B, New York",
            specialInstructions = "Hang suits in protective garment bag.",
            totalPriceFormatted = "Rp 70.000",
            createdAtFormatted = "Aug 20, 2026",
            driverName = "Sarah Jenkins",
            driverPhone = "+1 (555) 876-5432"
        )

        val historyOrder2 = LaundryOrder(
            id = "ord_1920",
            orderNumber = "#LP-1920",
            items = listOf(
                OrderItem(expressWash, 5.0)
            ),
            status = OrderStatus.DELIVERED,
            progress = 1.0f,
            bagCount = 2,
            summaryText = "Express Wash • 5 Kg",
            estimatedCompletion = "Delivered on Aug 15, 19:45",
            scheduledPickupTime = "Aug 15, 13:00",
            pickupAddress = "452 Elm Street, Apt 3B, New York",
            deliveryAddress = "452 Elm Street, Apt 3B, New York",
            specialInstructions = "Urgent business trip laundry.",
            totalPriceFormatted = "Rp 75.000",
            createdAtFormatted = "Aug 15, 2026",
            driverName = "David Chen",
            driverPhone = "+1 (555) 234-5678"
        )

        _orders.value = listOf(activeOrder1, historyOrder1, historyOrder2)
    }

    fun placeOrder(
        items: List<OrderItem>,
        pickupDate: String,
        pickupTimeSlot: String,
        specialInstructions: String,
        address: String,
        bagCount: Int = 1
    ): LaundryOrder {
        val total = items.sumOf { it.service.pricePerUnit * it.quantity }
        val randomNum = (2050..2999).random()
        val summary = items.joinToString(" + ") { "${it.service.name} (${it.quantity.toInt()} ${it.service.unit})" }

        val newOrder = LaundryOrder(
            id = "ord_${UUID.randomUUID().toString().take(8)}",
            orderNumber = "#LP-$randomNum",
            items = items,
            status = OrderStatus.PICKUP_SCHEDULED,
            progress = 0.15f,
            bagCount = bagCount.coerceAtLeast(1),
            summaryText = summary,
            estimatedCompletion = "$pickupDate, 19:00",
            scheduledPickupTime = "$pickupDate, $pickupTimeSlot",
            pickupAddress = address.ifBlank { _userProfile.value.primaryAddress },
            deliveryAddress = address.ifBlank { _userProfile.value.primaryAddress },
            specialInstructions = specialInstructions,
            totalPriceFormatted = "Rp ${String.format("%,d", total.toLong()).replace(',', '.')}",
            createdAtFormatted = "Just now",
            driverName = "Michael Rogers",
            driverPhone = "+1 (555) 432-1098"
        )

        _orders.value = listOf(newOrder) + _orders.value
        _userProfile.value = _userProfile.value.copy(
            totalOrders = _userProfile.value.totalOrders + 1,
            totalKgCleaned = _userProfile.value.totalKgCleaned + items.sumOf { it.quantity }
        )
        return newOrder
    }

    fun updateOrderStatus(orderId: String, nextStatus: OrderStatus) {
        _orders.value = _orders.value.map { order ->
            if (order.id == orderId) {
                val progress = when (nextStatus) {
                    OrderStatus.PICKUP_SCHEDULED -> 0.15f
                    OrderStatus.PICKED_UP -> 0.35f
                    OrderStatus.WASHING -> 0.60f
                    OrderStatus.IRONING -> 0.80f
                    OrderStatus.OUT_FOR_DELIVERY -> 0.90f
                    OrderStatus.DELIVERED -> 1.0f
                }
                order.copy(status = nextStatus, progress = progress)
            } else {
                order
            }
        }
    }

    fun updateUserAddress(newAddress: String) {
        _userProfile.value = _userProfile.value.copy(primaryAddress = newAddress)
    }

    fun updatePreferences(detergent: String, waterTemp: String, softener: Boolean, folding: String) {
        _userProfile.value = _userProfile.value.copy(
            preferences = _userProfile.value.preferences.copy(
                detergentType = detergent,
                waterTemp = waterTemp,
                softener = softener,
                foldingStyle = folding
            )
        )
    }
}
