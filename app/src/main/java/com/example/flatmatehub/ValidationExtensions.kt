package com.example.flatmatehub

import android.util.Patterns

/**
 * Comprueba si el texto tiene formato de correo electrónico válido.
 *
 * @return `true` si no está vacío y cumple el patrón estándar de email.
 */
fun String.esEmailValido(): Boolean {
    return this.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(this.trim()).matches()
}

/**
 * Comprueba si la contraseña cumple el mínimo de 4 caracteres establecido en FlatmateHub.
 *
 * @return `true` si tiene 4 o más caracteres.
 */
fun String.esPasswordValida(): Boolean {
    return this.length >= 4
}

/**
 * Comprueba si el teléfono contiene al menos 9 dígitos numéricos.
 *
 * @return `true` si es un número de teléfono válido.
 */
fun String.esTelefonoValido(): Boolean {
    return this.count { it.isDigit() } >= 9
}