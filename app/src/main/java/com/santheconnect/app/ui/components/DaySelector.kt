package com.santheconnect.app.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.santheconnect.app.utils.Constants

@Composable
fun DaySelector(
    selectedDay: String,
    onDaySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(Constants.SANTHE_DAYS) { day ->
            CategoryChip(
                category = day.take(3), // Mon, Tue, etc.
                isSelected = selectedDay == day,
                onClick = { onDaySelected(day) }
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
    }
}
