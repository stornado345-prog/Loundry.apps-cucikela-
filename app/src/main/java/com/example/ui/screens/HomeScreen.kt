package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LaundryOrder
import com.example.model.LaundryService
import com.example.model.UserProfile
import com.example.ui.components.ActiveOrderCard
import com.example.ui.components.HomeTopAppBar
import com.example.ui.components.PopularServiceCard
import com.example.ui.components.QuickActionGrid
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.Secondary
import com.example.ui.theme.SurfaceContainerLowest

@Composable
fun HomeScreen(
    userProfile: UserProfile,
    activeOrder: LaundryOrder?,
    popularServices: List<LaundryService>,
    onSchedulePickupClick: () -> Unit,
    onNewOrderClick: () -> Unit,
    onTrackClick: (orderId: String) -> Unit,
    onHistoryClick: () -> Unit,
    onServicesClick: () -> Unit,
    onServiceSelected: (LaundryService) -> Unit,
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        HomeTopAppBar(
            userName = userProfile.name,
            avatarUrl = userProfile.avatarUrl,
            onAvatarClick = onProfileClick,
            onNotificationClick = onNotificationClick
        )

        // Scrollable Body Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(modifier = Modifier.height(2.dp))

            // Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Primary, Secondary)
                        )
                    )
                    .padding(20.dp)
                    .testTag("hero_banner")
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Fresh Clothes.\nDelivered.",
                        style = MaterialTheme.typography.displayLarge,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 34.sp
                    )

                    Text(
                        text = "Premium care for your garments.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Schedule Pickup Pill Button
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onSchedulePickupClick() }
                            .testTag("schedule_pickup_hero_button"),
                        shape = RoundedCornerShape(24.dp),
                        color = SurfaceContainerLowest,
                        shadowElevation = 2.dp
                    ) {
                        Text(
                            text = "Schedule Pickup",
                            color = Primary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 22.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            // Quick Actions Grid (4 Icons)
            QuickActionGrid(
                onNewOrderClick = onNewOrderClick,
                onTrackClick = {
                    if (activeOrder != null) {
                        onTrackClick(activeOrder.id)
                    } else {
                        onHistoryClick()
                    }
                },
                onHistoryClick = onHistoryClick,
                onServicesClick = onServicesClick
            )

            // Active Order Section
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Active Order",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (activeOrder != null) {
                        Text(
                            text = "View details",
                            style = MaterialTheme.typography.labelLarge,
                            color = Primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clickable { onTrackClick(activeOrder.id) }
                                .testTag("view_active_order_link")
                        )
                    }
                }

                if (activeOrder != null) {
                    ActiveOrderCard(
                        order = activeOrder,
                        onClick = { onTrackClick(activeOrder.id) }
                    )
                } else {
                    // Friendly Empty State Card
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSchedulePickupClick() }
                            .testTag("empty_active_order_card"),
                        shape = RoundedCornerShape(16.dp),
                        color = SurfaceContainerLowest,
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "No laundry in progress",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Tap to schedule your first pickup today",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = Primary
                            )
                        }
                    }
                }
            }

            // Popular Services Section
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Popular Services",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "See all",
                        style = MaterialTheme.typography.labelLarge,
                        color = Primary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clickable { onServicesClick() }
                            .testTag("see_all_services_link")
                    )
                }

                // Horizontal Carousel
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(popularServices, key = { it.id }) { service ->
                        PopularServiceCard(
                            service = service,
                            onClick = { onServiceSelected(service) }
                        )
                    }
                }
            }

            // Bottom space for bottom navigation bar
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
