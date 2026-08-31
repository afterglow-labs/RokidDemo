package com.blue.glassesapp.common.model

/**
 * Process a color value. If the input is valid, keep only the green channel.
 */
fun processColorValue(color: String): String {
    // Check whether this is a valid ARGB format (#AARRGGBB).
    if (color.matches(Regex("#[0-9a-fA-F]{8}"))) {
        // Parse ARGB channel values.
        val alpha = color.substring(1, 3)
        val red = color.substring(3, 5)
        val green = color.substring(5, 7)
        val blue = color.substring(7, 9)

        // Return a color value with only the green channel retained and red/blue channels set to 00.
        return "#$alpha${"00"}$green${"00"}"
    }
    // Check whether this is a valid RGB format (#RRGGBB).
    else if (color.matches(Regex("#[0-9a-fA-F]{6}"))) {
        // Parse RGB channel values.
        val red = color.substring(1, 3)
        val green = color.substring(3, 5)
        val blue = color.substring(5, 7)

        // Return a color value with only the green channel retained and red/blue channels set to 00.
        return "#FF${"00"}$green${"00"}"
    }
    // If this is not a valid color format, return the original value directly.
    else {
        throw IllegalArgumentException("Invalid color format: $color")
    }
}