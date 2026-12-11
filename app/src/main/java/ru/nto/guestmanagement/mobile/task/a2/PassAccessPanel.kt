package ru.nto.guestmanagement.mobile.task.a2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.data.TimeProvider
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.ui.PassQr
import ru.nto.guestmanagement.mobile.ui.TestIds
import ru.nto.guestmanagement.mobile.ui.statusColor

/** A2. Метка статуса и QR-код (или заглушка «QR-код недоступен»). */
@Composable
fun PassAccessPanel(data: PassData, timeProvider: TimeProvider, modifier: Modifier = Modifier) {
    val currentTime = timeProvider.now()
    val currentStatus = calculatePassStatus(data.pass, data.scans, currentTime)
    val colorValue = resolveStatusColor(currentStatus)

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = resolveStatusLabel(currentStatus),
            modifier = Modifier
                .statusColor(colorValue)
                .testTag(TestIds.PASS_STATUS),
            color = colorValue,
            style = MaterialTheme.typography.titleMedium
        )

        if (currentStatus == PassStatus.ACTIVE) {
            PassQr(content = data.pass.qrCode)
        } else {
            Text(
                text = stringResource(R.string.qr_unavailable),
                modifier = Modifier.testTag(TestIds.PASS_QR_HIDDEN),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}