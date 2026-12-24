package ru.otus.otuskotlin.mybag.mappers.v1.exceptions

class UnknownRequestClass(val clazz: Class<*>) :
    RuntimeException("Wrong request class $clazz")