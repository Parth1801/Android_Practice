package widgets.widgets

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.sampleproject.ui.theme.secondaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar() {
    TopAppBar(
        modifier = Modifier.height(32.dp),   // 👈 custom height
        title = {},
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = secondaryColor
        )
    )

}


@Composable
fun GetDynamicSpace(
    dpHeight: Dp = 0.dp,
    dpWidth: Dp = 0.dp
) {
    Spacer(
        modifier = Modifier
            .height(dpHeight)
            .width(dpWidth)
    )
}