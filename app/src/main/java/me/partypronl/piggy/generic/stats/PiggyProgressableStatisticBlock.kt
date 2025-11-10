package me.partypronl.piggy.generic.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PiggyProgressableStatisticBlock(
    value: String,
    name: String,
    progress: Float,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) = Column(
    modifier = modifier
        .height(160.dp)
        .background(
            color = MaterialTheme.colorScheme.onSurface,
            shape = RoundedCornerShape(24.dp),
        )
        .padding(16.dp),
) {
    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.surfaceContainerHighest) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.displayMedium,
                )

                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }

            icon()
        }

        Spacer(modifier = Modifier.weight(1F))

        Box(
            modifier = Modifier
                .height(8.dp)
                .fillMaxWidth()
                .background(
                    color = LocalContentColor.current.copy(alpha = 0.2F),
                    shape = CircleShape,
                )
        ) {
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .fillMaxWidth(progress)
                    .background(
                        color = LocalContentColor.current,
                        shape = CircleShape,
                    )
            )
        }
    }
}
