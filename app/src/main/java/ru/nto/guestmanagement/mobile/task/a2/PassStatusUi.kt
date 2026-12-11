package ru.nto.guestmanagement.mobile.task.a2

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.model.PassStatus

@StringRes
fun getStatusTextRes(passStatus: PassStatus): Int = when (passStatus) {
    PassStatus.ACTIVE -> R.string.pass_status_active
    PassStatus.NOT_STARTED -> R.string.pass_status_not_started
    PassStatus.EXPIRED -> R.string.pass_status_expired
    PassStatus.EXHAUSTED -> R.string.pass_status_exhausted
    PassStatus.BLOCKED -> R.string.pass_status_blocked
}

fun getStatusColorRes(passStatus: PassStatus): Int = when (passStatus) {
    PassStatus.ACTIVE -> R.color.status_active
    PassStatus.NOT_STARTED -> R.color.status_not_started
    PassStatus.EXPIRED -> R.color.status_expired
    PassStatus.EXHAUSTED -> R.color.status_exhausted
    PassStatus.BLOCKED -> R.color.status_blocked
}

@Composable
fun resolveStatusLabel(passStatus: PassStatus): String = stringResource(getStatusTextRes(passStatus))

@Composable
fun resolveStatusColor(passStatus: PassStatus): Color = colorResource(getStatusColorRes(passStatus))