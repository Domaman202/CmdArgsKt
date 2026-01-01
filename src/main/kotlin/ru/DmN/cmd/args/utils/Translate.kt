package ru.DmN.cmd.args.utils

import ru.DmN.translate.Language
import ru.DmN.translate.TranslationKey
import ru.DmN.translate.exception.ReflectiveThrowableTranslator
import ru.DmN.translate.provider.ResourceTranslationProvider

internal object Translate : ResourceTranslationProvider("ru/DmN/cmd/args/lang") {
    inline fun <reified T> of(language: Language, vararg args: Pair<String, Any?>): String =
        this.translate(language, TranslationKey.of<T>(), *args)
    inline fun <reified T> of(language: Language, category: String, vararg args: Pair<String, Any?>): String =
        this.translate(language, TranslationKey.of<T>(category), *args)
}
