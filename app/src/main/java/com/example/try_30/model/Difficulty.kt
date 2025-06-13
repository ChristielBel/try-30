package com.example.try_30.model

enum class Difficulty(val emoji: String, val label: String) {
    EASY("🟢", "Easy"),
    MEDIUM("🟡", "Medium"),
    HARD("🔴", "Hard");

    override fun toString(): String = "$emoji $label"
}