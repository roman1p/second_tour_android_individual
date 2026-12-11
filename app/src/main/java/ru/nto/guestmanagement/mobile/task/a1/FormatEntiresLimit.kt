package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R

@Composable
fun formatEntriesLimit(maxEntries : Int) : String {
    if(maxEntries == 1){
        return stringResource(R.string.pass_single_entry)
    }
    return stringResource(selectWordResource(maxEntries), maxEntries)
}

private fun selectWordResource(entryCount : Int) : Int {
    val mod100 = entryCount % 100
    val mod10 = entryCount % 10
    return when {
        mod100 in 11..14 -> R.string.pass_entries_limit_many
        mod10 == 1 -> R.string.pass_entries_limit_one
        mod10 in 2..4 -> R.string.pass_entries_limit_few
        else -> R.string.pass_entries_limit_many
    }
}