package widgets.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,                     // 👈 NEW
    backgroundColor: Color = Color.Black,
    disabledBackgroundColor: Color = Color.Gray, // 👈 NEW
    textColor: Color = Color.White,
    disabledTextColor: Color = Color.LightGray,  // 👈 NEW
    cornerRadius: Dp = 8.dp,
    showShadow: Boolean = true
) {
    val bgColor = if (enabled) backgroundColor else disabledBackgroundColor
    val txtColor = if (enabled) textColor else disabledTextColor

    Box(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (showShadow && enabled)
                    Modifier.shadow(6.dp, RoundedCornerShape(cornerRadius))
                else Modifier
            )
            .background(bgColor, RoundedCornerShape(cornerRadius))
            .then(
                if (enabled) Modifier.clickable { onClick() }
                else Modifier // 👈 disabled, not clickable
            )
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = txtColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/* ---------------------- CUSTOM OUTLINED BUTTON ---------------------- */
@Composable
fun CustomOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,                          // 👈 NEW
    borderColor: Color = Color.Black,
    disabledBorderColor: Color = Color.Gray,          // 👈 NEW
    textColor: Color = Color.Black,
    disabledTextColor: Color = Color.Gray,            // 👈 NEW
    cornerRadius: Dp = 8.dp
) {
    val tColor = if (enabled) textColor else disabledTextColor
    val bColor = if (enabled) borderColor else disabledBorderColor

    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, bColor, RoundedCornerShape(cornerRadius))
            .then(
                if (enabled) Modifier.clickable { onClick() }
                else Modifier
            )
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = tColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
