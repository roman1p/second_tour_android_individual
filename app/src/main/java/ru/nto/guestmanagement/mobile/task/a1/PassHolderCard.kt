package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.model.PassDetails
import ru.nto.guestmanagement.mobile.ui.TestIds

@Composable
fun PassHolderCard(pass: PassDetails, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        Text(
            modifier = Modifier.testTag(TestIds.PASS_HOLDER),
            text = pass.visitor.fullName,
            style = MaterialTheme.typography.titleMedium
        )

        val orgName = pass.visitor.organization
        if (!orgName.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                modifier = Modifier.testTag(TestIds.PASS_ORGANIZATION),
                text = orgName,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            modifier = Modifier.testTag(TestIds.PASS_VALID_PERIOD),
            text = formatValidPeriod(pass.validFrom, pass.validTo),
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = formatEntriesLimit(pass.maxEntries),
            modifier = Modifier.testTag(TestIds.PASS_ENTRIES_LIMIT),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}