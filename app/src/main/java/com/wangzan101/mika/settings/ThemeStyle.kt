package com.wangzan101.mika.settings

/** ANVIA uses one locked visual identity: maximalist Liquid Glass. */
enum class ThemeStyle {
    LiquidGlass;

    companion object {
        fun parse(value: String?): ThemeStyle = LiquidGlass
    }
}
