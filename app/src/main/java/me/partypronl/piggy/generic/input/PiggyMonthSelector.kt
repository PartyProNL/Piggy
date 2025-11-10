package me.partypronl.piggy.generic.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import kotlinx.datetime.Month
import me.partypronl.piggy.R
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun PiggyMonthSelector(
    currentMonth: Month,
    onClickNextMonth: (() -> Unit)?,
    onClickPreviousMonth: (() -> Unit)?,
    modifier: Modifier = Modifier,
) = Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
) {
    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = Modifier.weight(1F),
    ) {
       onClickPreviousMonth?.let {
           IconButton(onClick = it) {
               Icon(
                   painter = painterResource(R.drawable.ic_chevron_left),
                   contentDescription = stringResource(R.string.month_selector_previous),
               )
           }
       }
    }

    Text(
        text = currentMonth.getDisplayName(TextStyle.FULL, Locale.getDefault()),
        style = MaterialTheme.typography.bodyLarge,
    )

    Box(
        contentAlignment = Alignment.CenterEnd,
        modifier = Modifier.weight(1F),
    ) {
        onClickNextMonth?.let {
            IconButton(onClick = it) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_right),
                    contentDescription = stringResource(R.string.month_selector_next),
                )
            }
        }
    }
}
