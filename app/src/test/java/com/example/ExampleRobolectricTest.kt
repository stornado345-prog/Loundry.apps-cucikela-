package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LaundryRepository
import com.example.model.OrderStatus
import com.example.model.ServiceCategory
import com.example.viewmodel.LaundryViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context matches LaundryPro`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("LaundryPro", appName)
    }

    @Test
    fun `repository provides seeded services and active orders`() {
        val repository = LaundryRepository()
        val services = repository.services.value
        val orders = repository.orders.value

        assertTrue(services.isNotEmpty())
        assertTrue(orders.isNotEmpty())

        val washFold = services.find { it.category == ServiceCategory.WASH_AND_FOLD }
        assertNotNull(washFold)
    }

    @Test
    fun `viewModel can add to cart and advance order status`() {
        val repository = LaundryRepository()
        val viewModel = LaundryViewModel(repository)

        val service = repository.services.value.first()
        viewModel.addToCart(service, 2.0)
        assertEquals(1, viewModel.cartItems.value.size)

        val activeOrderId = repository.orders.value.first().id
        viewModel.advanceOrderStatus(activeOrderId)
        val updatedOrder = repository.orders.value.first { it.id == activeOrderId }
        assertEquals(OrderStatus.PICKED_UP, updatedOrder.status)
    }
}
