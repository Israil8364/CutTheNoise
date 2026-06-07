package dev.akhtar.cutthenoise.data.local.llm

interface LlmCallback {
    fun onToken(token: String)
}