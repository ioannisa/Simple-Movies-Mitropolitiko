package com.example.simplemovies.components

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

typealias StringResource = Int

sealed class UiText {
    data class DynamicString(val value: String): UiText()

    class StringResourceId(
        @param:StringRes val id: StringResource,
        val args: Array<Any> = arrayOf()
    ): UiText()

    @Composable
    fun asString(): String {
        return when(this) {
            is DynamicString -> value
            is StringResourceId -> stringResource(id, *args)
        }
    }

    fun asString(context: Context): String {
        return when(this) {
            is DynamicString -> value
            is StringResourceId -> context.getString(id, *args)
        }
    }
}