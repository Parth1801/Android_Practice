package widgets.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sampleproject.R
import com.example.sampleproject.ui.theme.backgroundLightGreen

/* ------------------------------- DATA ------------------------------- */

data class OnboardingPage(
    val image: Int,
    val title: String,
    val subtitle: String
)

// Dummy sample pages
val onboardingPages = listOf(
    OnboardingPage(
        image = R.drawable.pageview1,
        title = "Reduce Conflict",
        subtitle = "Syncin Terms of Service and Privacy Policy"
    ),
    OnboardingPage(
        image = R.drawable.pageview2,
        title = "Stay Organized",
        subtitle = "Manage your tasks easily"
    ),
    OnboardingPage(
        image = R.drawable.pageview3,
        title = "Communicate Better",
        subtitle = "Stay connected with your family"
    )
)

/* ------------------------------- SCREEN ------------------------------- */

@Composable
fun OnboardingScreen() {

    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundLightGreen),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            OnboardingPageItem(onboardingPages[page])
        }


        DotsIndicator(
            totalDots = onboardingPages.size,
            selectedIndex = pagerState.currentPage
        )

    }
}

/* ------------------------------- DOT INDICATOR ------------------------------- */

@Composable
fun DotsIndicator(
    totalDots: Int,
    selectedIndex: Int,
    selectedColor: Color = Color.Black,
    unSelectedColor: Color = Color.Gray
) {

    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        repeat(totalDots) { index ->
            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(if (index == selectedIndex) 10.dp else 8.dp)
                    .background(
                        color = if (index == selectedIndex) selectedColor else unSelectedColor,
                        shape = CircleShape // 🔥 FIXED — this handles perfect dots
                    )
            )
        }
    }
}

/* ------------------------------- PAGE ITEM ------------------------------- */

@Composable
fun OnboardingPageItem(page: OnboardingPage) {

    Column(
        modifier = Modifier
            .fillMaxSize()   // 👈 Fills whole page
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Image(
            painter = painterResource(id = page.image),
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )

        GetDynamicSpace(dpHeight = 10.dp)

        Text(
            text = page.title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )


    }
}
