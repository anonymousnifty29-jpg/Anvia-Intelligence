package com.wangzan101.mika.settings

/** Seven selectable visual design presets for the app surface palette. */
enum class ThemeStyle {
    Minimal, LiquidGlass, Brutalist, Maximal, Neumorphic, Frontier, Classic;

    companion object {
        fun parse(value: String?): ThemeStyle =
            entries.firstOrNull { it.name == value } ?: LiquidGlass
    }
}
