package com.example.worldcup2026.presentation.onboarding

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.worldcup2026.R
import com.example.worldcup2026.ui.theme.GoldPrimary
import com.example.worldcup2026.ui.theme.WCCard
import kotlinx.coroutines.launch

data class OnboardingPage(
    val emoji: String,
    val title: String,
    val description: String
)

val onboardingPages = listOf(
    OnboardingPage(
        emoji = "⚽",
        title = "Dobrodošli u Panini WC 2026!",
        description = "Digitalni album sličica za FIFA World Cup 2026. Prati svoju kolekciju na jednom mestu!"
    ),
    OnboardingPage(
        emoji = "📋",
        title = "Pregled albuma",
        description = "Na početnom ekranu vidiš sve sekcije — FWC, Coca-Cola i sve grupe od A do L sa timovima."
    ),
    OnboardingPage(
        emoji = "✅",
        title = "Dodaj sličice",
        description = "Klikni na tim, pa na sličicu — izaberi 'Dodaj' kada kupiš sličicu. Klikni opet za duplikat!"
    ),
    OnboardingPage(
        emoji = "🔄",
        title = "Duplikati i razmena",
        description = "U Statistici vidiš sve duplikate. Podeli listu sa prijateljima i dogovorite razmenu!"
    ),
    OnboardingPage(
        emoji = "🔍",
        title = "Pretraga",
        description = "Traži bilo kojeg igrača ili sličicu po kodu. Brzo i lako pronađi šta tražiš!"
    ),
    OnboardingPage(
        emoji = "📤",
        title = "Deljenje lista",
        description = "U Podešavanjima možeš da podeliš listu duplikata, nedostajućih ili da zatražiš određene sličice od prijatelja."
    )
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()

    val finish = {
        viewModel.completeOnboarding()
        onFinish()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background_wc26),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(48.dp))

            Text(
                text = "Panini WC 2026",
                style = MaterialTheme.typography.titleMedium,
                color = GoldPrimary,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                val item = onboardingPages[page]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item.emoji,
                        fontSize = 80.sp
                    )
                    Spacer(Modifier.height(24.dp))
                    WCCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = item.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                repeat(onboardingPages.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (index == pagerState.currentPage) 12.dp else 8.dp)
                            .background(
                                color = if (index == pagerState.currentPage)
                                    GoldPrimary
                                else
                                    Color.White.copy(alpha = 0.4f),
                                shape = CircleShape
                            )
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = finish) {
                    Text(
                        "Preskoči",
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }

                Button(
                    onClick = {
                        if (pagerState.currentPage < onboardingPages.size - 1) {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else {
                            finish()
                        }
                    }
                ) {
                    Text(
                        if (pagerState.currentPage < onboardingPages.size - 1)
                            "Sledeće ➡"
                        else
                            "Počni! 🎉"
                    )
                }
            }
        }
    }
}