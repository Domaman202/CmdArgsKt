package ru.DmN.cmd.args.utils

import ru.DmN.translate.Language
import ru.DmN.translate.TranslationKey
import ru.DmN.translate.exception.ITranslatedThrowable
import ru.DmN.translate.exception.ThrowableTranslator

class ParserIllegalArgumentException(message: TranslationKey, vararg args: Pair<String, Any?>) : IllegalArgumentException(), ITranslatedThrowable<ParserIllegalArgumentException> {
    private val translatingMessage: TranslationKey = message
    private val translatingMessageArguments: Array<out Pair<String, Any?>> = args
    override val translator: ThrowableTranslator<ParserIllegalArgumentException> get() = Translator
    override val message: String get() = translator.translate(Language.ENGLISH, this)

    private object Translator : ThrowableTranslator<ParserIllegalArgumentException>() {
        override fun translate(language: Language, throwable: ParserIllegalArgumentException): String =
            Translate.translate(language, throwable.translatingMessage, *throwable.translatingMessageArguments)
    }
}