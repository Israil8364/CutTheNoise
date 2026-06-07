package dev.akhtar.cutthenoise.presentation

import dev.akhtar.cutthenoise.domain.model.Persona

sealed interface ReframeUiState {
    data object Idle : ReframeUiState

    data class Processing(
        val cards: List<PersonaCardUi>
    ) : ReframeUiState

    data class Done(
        val cards: List<PersonaCardUi>
    ) : ReframeUiState

    data class Error(val message: String) : ReframeUiState
}

data class PersonaCardUi(
    val persona: Persona,
    val content: String,
    val isGenerating: Boolean,
    val shouldAnimate: Boolean = true
)
