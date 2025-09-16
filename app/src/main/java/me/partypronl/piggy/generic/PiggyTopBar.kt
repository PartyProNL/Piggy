package me.partypronl.piggy.generic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.partypronl.piggy.R

@Composable
fun PiggyTopBar(
    modifier: Modifier = Modifier,
) = Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.Center,
    modifier = modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .padding(vertical = 20.dp),
) {
    Icon(
        painter = painterResource(R.drawable.ic_piggy),
        contentDescription = stringResource(R.string.piggy_logo_alt),
        tint = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .size(18.dp)
            .padding(end = 4.dp),
    )

    Text(
        text = stringResource(R.string.app_name).uppercase(),
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
    )
}
