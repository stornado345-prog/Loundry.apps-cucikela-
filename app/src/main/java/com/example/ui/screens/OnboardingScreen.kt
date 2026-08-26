package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.Primary

data class OnboardingSlideData(
    val title: String,
    val description: String,
    val imageUrl: String
)

@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    val slides = listOf(
        OnboardingSlideData(
            title = "Fresh Clothes, Less Effort",
            description = "Schedule your laundry with a few taps. We handle the sorting, washing, and folding so you don't have to.",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBTvpJDZDRlGNwfz1mJXa23GXw7dW3r1DTSJFqriZX5jEL4kK7LTqc8P5I7JR597W-eApCb0c2MbnAeD5o70YDXjD_zvoKE6Y0saYD6Nn9qwxN-HFjY0KyGYx7RA93PiKksPYnKUlwwYZwAW4e7F5eDZw57jRSZGaj6FTWRR-piHbK9EzIVQoH9rHLefBcpbZFF8BvLAwLArYpglv3Gr7vWIkX45q0R8-NSEHatWCjzWJdqrIwsQ21Y"
        ),
        OnboardingSlideData(
            title = "Track Every Laundry Order",
            description = "Stay updated from pickup to delivery. Know exactly where your clothes are at every stage of the process.",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuB5mG9OzMVJBgdjfpyjZOMZt66obwHzgRKm2uiNBurZVuK7viTkB6k7ROqNuo7u___Lgbef7Tu0u8k4E21UauUjGW5MrD4Wp__1pOCNoj53Oe9tWvzkoiNXLG8AF9S6TlNjFxFQnjetD-1SCNnowkKra7aflkNSsVNkqn0LYjo5T8yaeBnyy72-aldYZCdyTF98sBuB1jjitnl1s0l6QvWc2zeN5uL7MoB2Ohy68Si7MYeOdXl8jvF7"
        ),
        OnboardingSlideData(
            title = "Pickup & Delivery Made Simple",
            description = "Choose convenient time slots. We'll pick up your dirty laundry and return it fresh and clean to your door.",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuDcgHLFw28_wMwcG_cfjex1IoW816MGrdoohGHq8uSMi5A8cin2bsthW52ZrDBvPeO5Yr06u9BLy0XABPZuiQtBLq9Y2PMxb1LlpmBws18jGWDWne8w8neBgF5_R7viXpI9cpKbagrwBw-EXwGGfGMI_9AyU7SbpmabMC0j8FhfuDPb7Yf89S2ESsYO3l5ki4dZmt3LEYjZlbO9abOatp9Y3vFas-QE-a3XTKllAu9mDoyYViSlqdya"
        )
    )

    var currentSlideIndex by remember { mutableIntStateOf(0) }
    val currentSlide = slides[currentSlideIndex]

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Skip Button top right
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            TextButton(
                onClick = onFinish,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .testTag("skip_onboarding_button")
            ) {
                Text(
                    text = "Skip",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Center Content Slide
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 80.dp, bottom = 120.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedContent(
                targetState = currentSlide,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "slide_content"
            ) { slide ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Illustration container
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerLow),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = slide.imageUrl,
                            contentDescription = slide.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = slide.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = slide.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }
            }
        }

        // Bottom Controls: Indicators + Buttons
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animated Indicator Dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                slides.indices.forEach { index ->
                    val isActive = index == currentSlideIndex
                    val width by animateDpAsState(
                        targetValue = if (isActive) 24.dp else 8.dp,
                        label = "dot_w"
                    )
                    val color by animateColorAsState(
                        targetValue = if (isActive) Primary else MaterialTheme.colorScheme.surfaceVariant,
                        label = "dot_c"
                    )

                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .width(width)
                            .clip(CircleShape)
                            .background(color)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (currentSlideIndex > 0) {
                    TextButton(
                        onClick = { currentSlideIndex-- },
                        modifier = Modifier
                            .height(56.dp)
                            .testTag("onboarding_back_button")
                    ) {
                        Text(
                            text = "Back",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Button(
                    onClick = {
                        if (currentSlideIndex < slides.size - 1) {
                            currentSlideIndex++
                        } else {
                            onFinish()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("onboarding_next_button"),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary,
                        contentColor = androidx.compose.ui.graphics.Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (currentSlideIndex == slides.size - 1) "Get Started" else "Next",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (currentSlideIndex < slides.size - 1) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
