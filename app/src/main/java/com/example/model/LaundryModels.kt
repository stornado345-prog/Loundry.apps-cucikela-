package com.example.model

enum class ServiceCategory(val displayName: String) {
    ALL("All"),
    WASH_AND_FOLD("Wash & Fold"),
    DRY_CLEANING("Dry Cleaning"),
    IRONING("Ironing"),
    EXPRESS("Express")
}

data class LaundryService(
    val id: String,
    val name: String,
    val category: ServiceCategory,
    val priceFormatted: String,
    val pricePerUnit: Double,
    val unit: String, // "Kg" or "Pcs" or "item"
    val durationText: String,
    val description: String,
    val iconName: String,
    val imageUrl: String,
    val isExpress: Boolean = false,
    val startingPriceText: String = ""
)

enum class OrderStatus(val displayName: String, val stepIndex: Int) {
    PICKUP_SCHEDULED("Scheduled", 0),
    PICKED_UP("Picked Up", 1),
    WASHING("Washing", 2),
    IRONING("Ironing & Folding", 3),
    OUT_FOR_DELIVERY("Out for Delivery", 4),
    DELIVERED("Delivered", 5)
}

data class OrderItem(
    val service: LaundryService,
    val quantity: Double // e.g. 3.0 kg or 2 pcs
)

data class LaundryOrder(
    val id: String,
    val orderNumber: String,
    val items: List<OrderItem>,
    val status: OrderStatus,
    val progress: Float, // 0.0f to 1.0f
    val bagCount: Int,
    val summaryText: String,
    val estimatedCompletion: String,
    val scheduledPickupTime: String,
    val pickupAddress: String,
    val deliveryAddress: String,
    val specialInstructions: String = "",
    val totalPriceFormatted: String,
    val createdAtFormatted: String,
    val driverName: String = "David Chen",
    val driverPhone: String = "+1 (555) 234-5678"
)

data class LaundryPreference(
    val detergentType: String = "Eco-Friendly Fresh",
    val waterTemp: String = "Cold Wash (30°C)",
    val softener: Boolean = true,
    val foldingStyle: String = "Neat Flat Fold",
    val hangerForShirts: Boolean = true
)

data class UserProfile(
    val id: String = "u1",
    val name: String = "Alex",
    val email: String = "alex.walker@example.com",
    val phone: String = "+1 (555) 382-9912",
    val avatarUrl: String = "https://lh3.googleusercontent.com/aida-public/AB6AXuDlGa5xBhWnWzHn6Yk0iSZ8Lal4WNMr2kPerEEO78z_28vPzjmVte5yMIuMcQcuR_JardxQntONywbGAbs641Uc6uC1y9iRcrEqPItcOZg-8fn3KWAXIDRKPCf-Hl8ojF1Rb3Xvw2cnVNk1z4utt8VP0o6eAdiHcnrMROI_E0WtFyAMKApPHRVBBfurrrOqmSVqs8wM9DZB4_8D-W4pTC4SxUiebALha91gzd58CWyicwJNPKN2BRlA",
    val primaryAddress: String = "452 Elm Street, Apt 3B, New York, NY",
    val totalOrders: Int = 14,
    val totalKgCleaned: Double = 52.5,
    val preferences: LaundryPreference = LaundryPreference()
)
