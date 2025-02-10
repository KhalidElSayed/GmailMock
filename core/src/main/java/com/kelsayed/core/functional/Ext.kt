package com.kelsayed.core.functional

fun Boolean?.orDefault(default: Boolean = false): Boolean = this ?: default

fun <T, R> List<T>?.mapOrDefault(defaultList: List<R> = emptyList(), transform: (T) -> R): List<R> {
    return this?.map(transform) ?: defaultList
}