package me.partypronl.piggy.generic.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
fun PiggyStatisticBlock(
    value: String,
    name: String,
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
        Box(
            modifier = Modifier.align(Alignment.End),
        ) { icon() }

        Spacer(modifier = Modifier.weight(1F))

        Text(
            text = value,
            style = MaterialTheme.typography.displayMedium,
        )

        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
