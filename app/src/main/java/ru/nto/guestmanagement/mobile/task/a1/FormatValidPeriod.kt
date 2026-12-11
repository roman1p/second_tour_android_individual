package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

@Composable
fun formatValidPeriod(startTime : LocalDateTime, endTime : LocalDateTime) : String {
    val isSameDay = startTime.toLocalDate() == endTime.toLocalDate()

    if(isSameDay){
        return stringResource(
            R.string.pass_valid_same_day,
            startTime.format(dateFormatter),
            startTime.format(timeFormatter),
            endTime.format(timeFormatter)
        )
    } else {
        val startStr = "${startTime.format(dateFormatter)} ${startTime.format(timeFormatter)}"
        val endStr = "${endTime.format(dateFormatter)} ${endTime.format(timeFormatter)}"

        return stringResource(
            R.string.pass_valid_range,
            startStr,
            endStr
        )
    }
}