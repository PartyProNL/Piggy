package me.partypronl.piggy.generic.button

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import me.partypronl.piggy.R

@Composable
fun PiggyButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    @DrawableRes icon: Int = R.drawable.ic_arrow_right,
) = Button(
    onClick = onClick,
    enabled = enabled,
    colors = ButtonColors(
        containerColor = MaterialTheme.colorScheme.onSurface,
        contentColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7F),
        disabledContentColor = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.7F),
    ),
    contentPadding = PaddingValues(
        horizontal = 16.dp,
        vertical = 16.dp,
    ),
    shape = RoundedCornerShape(12.dp),
    modifier = modifier,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
    )

    Icon(
        painter = painterResource(icon),
        contentDescription = text,
        modifier = Modifier
            .padding(start = 4.dp)
            .size(20.dp),
    )
}
