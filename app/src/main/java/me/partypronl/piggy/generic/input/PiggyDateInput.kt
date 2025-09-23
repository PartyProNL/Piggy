package me.partypronl.piggy.generic.input

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import kotlinx.datetime.Instant
import me.partypronl.piggy.R
import me.partypronl.piggy.util.formatDate

@Composable
fun DateInput(
    value: Instant,
    label: String,
    onValueChange: (Instant) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDialog by remember { mutableStateOf(false) }
    val formattedDate = formatDate(value)

    PiggyOutlinedTextField(
        value = formattedDate,
        onValueChange = {},
        readOnly = true,
        label = label,
        modifier = modifier,
        trailingIcon = {
            IconButton(
                onClick = { showDialog = true }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_date),
                    contentDescription = stringResource(R.string.date_input_button_alt),
                )
            }
        },
    )

    if (showDialog) {
        val state = rememberDatePickerState(initialSelectedDateMillis = value.toEpochMilliseconds())

        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        state.selectedDateMillis?.let { onValueChange(Instant.fromEpochMilliseconds(it)) }
                    },
                ) {
                    Text(text = stringResource(R.string.date_picker_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(text = stringResource(R.string.date_picker_cancel))
                }
            }
        ) {
            DatePicker(state = state)
        }
    }
}
