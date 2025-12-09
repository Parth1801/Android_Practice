package widgets.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.sampleproject.ui.theme.backgroundLightGreen

@Composable
fun CustomScaffold(
    topBar: @Composable () -> Unit = { CustomAppBar() },
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = Modifier.background(backgroundLightGreen),
        topBar = { topBar() },
        content = { padding -> content(padding) }
    )
}
