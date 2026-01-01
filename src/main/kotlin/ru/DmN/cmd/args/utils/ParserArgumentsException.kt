package ru.DmN.cmd.args.utils

class ParserArgumentsException : RuntimeException {
    constructor(message: String) : super(message)
    constructor(message: String, cause: Throwable) : super(message, cause)
}