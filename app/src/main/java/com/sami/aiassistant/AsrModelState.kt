package com.sami.aiassistant

sealed interface AsrModelState {
    object Uninitialized: AsrModelState
    object Loading: AsrModelState
    object Ready: AsrModelState

    //This captures the exact scenario we described
    data class ForcedClosed(val reason: String): AsrModelState
}