package ru.nto.guestmanagement.mobile.task.a3

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.nto.guestmanagement.mobile.data.PassRepository
import ru.nto.guestmanagement.mobile.model.PassScreenState

/** A3. Логика загрузки и обновления данных пропуска. */
class PassLoadController(
    private val repository: PassRepository,
    private val scope: CoroutineScope,
) {
    private val mutableState = MutableStateFlow<PassScreenState>(PassScreenState.InitialLoading)
    val state: StateFlow<PassScreenState> = mutableState.asStateFlow()

    private var initialRequestMade = false
    private var runningJob: Job? = null

    fun start() {
        if (initialRequestMade) return
        initialRequestMade = true
        dispatchLoad()
    }

    fun refresh() {
        val snapshot = mutableState.value
        if (snapshot !is PassScreenState.Content) return
        if (requestInFlight()) return
        mutableState.value = snapshot.copy(isRefreshing = true)
        dispatchLoad()
    }

    fun retry() {
        if (mutableState.value !is PassScreenState.InitialError) return
        if (requestInFlight()) return
        mutableState.value = PassScreenState.InitialLoading
        dispatchLoad()
    }

    private fun requestInFlight(): Boolean = runningJob?.isActive == true

    private fun dispatchLoad() {
        runningJob = scope.launch {
            val outcome = repository.load()
            mutableState.value = if (outcome.isSuccess) {
                PassScreenState.Content(
                    data = outcome.getOrThrow(),
                    isRefreshing = false,
                    isOffline = false,
                )
            } else {
                resolveFailureState(outcome.exceptionOrNull())
            }
        }
    }

    private fun resolveFailureState(error: Throwable?): PassScreenState {
        val snapshot = mutableState.value
        return if (snapshot is PassScreenState.Content) {
            snapshot.copy(isRefreshing = false, isOffline = true)
        } else {
            PassScreenState.InitialError(error?.message ?: FALLBACK_ERROR_TEXT)
        }
    }

    private companion object {
        const val FALLBACK_ERROR_TEXT = "Не удалось загрузить пропуск"
    }
}