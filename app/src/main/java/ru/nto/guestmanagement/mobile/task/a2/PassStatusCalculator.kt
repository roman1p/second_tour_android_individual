package ru.nto.guestmanagement.mobile.task.a2

import ru.nto.guestmanagement.mobile.model.PassDetails
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.model.Scan
import ru.nto.guestmanagement.mobile.model.ScanDirection
import java.time.LocalDateTime

/** A2. Чистая функция: статус пропуска на момент [now] по правилу из технического задания. */
fun calculatePassStatus(pass: PassDetails, scans: List<Scan>, now: LocalDateTime): PassStatus {
    val entryScansCount = scans.count { record ->
        record.direction == ScanDirection.ENTRY && record.scannedAt <= now
    }

    return if (pass.revokedAt != null) {
        PassStatus.BLOCKED
    } else if (now < pass.validFrom) {
        PassStatus.NOT_STARTED
    } else if (now > pass.validTo) {
        PassStatus.EXPIRED
    } else if (entryScansCount >= pass.maxEntries) {
        PassStatus.EXHAUSTED
    } else {
        PassStatus.ACTIVE
    }
}