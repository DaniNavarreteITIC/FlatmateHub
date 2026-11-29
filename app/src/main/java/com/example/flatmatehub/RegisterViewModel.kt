package com.example.flatmatehub

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel para la pantalla de registro ([RegisterFragment]).
 * Gestiona la comprobación de todos los campos del formulario y coordina el alta en [FlatmateRepository].
 */
class RegisterViewModel : ViewModel() {

    private val _nameError = MutableLiveData<Int?>(null)
    val nameError: LiveData<Int?> get() = _nameError

    private val _surnameError = MutableLiveData<Int?>(null)
    val surnameError: LiveData<Int?> get() = _surnameError

    private val _phoneError = MutableLiveData<Int?>(null)
    val phoneError: LiveData<Int?> get() = _phoneError

    private val _emailError = MutableLiveData<Int?>(null)
    val emailError: LiveData<Int?> get() = _emailError

    private val _passwordError = MutableLiveData<Int?>(null)
    val passwordError: LiveData<Int?> get() = _passwordError

    private val _repeatPasswordError = MutableLiveData<Int?>(null)
    val repeatPasswordError: LiveData<Int?> get() = _repeatPasswordError

    private val _usuarioRegistrado = MutableLiveData<Usuario?>(null)
    val usuarioRegistrado: LiveData<Usuario?> get() = _usuarioRegistrado

    fun registrarUsuario(
        nombre: String,
        apellidos: String,
        telefono: String,
        email: String,
        password: String,
        passwordRepeat: String
    ) {
        _nameError.value = null
        _surnameError.value = null
        _phoneError.value = null
        _emailError.value = null
        _passwordError.value = null
        _repeatPasswordError.value = null

        var esValido = true

        if (nombre.isBlank()) {
            _nameError.value = R.string.error_empty_field
            esValido = false
        }

        if (apellidos.isBlank()) {
            _surnameError.value = R.string.error_empty_field
            esValido = false
        }

        if (telefono.isBlank()) {
            _phoneError.value = R.string.error_empty_field
            esValido = false
        } else if (!telefono.esTelefonoValido()) {
            _phoneError.value = R.string.error_invalid_phone
            esValido = false
        }

        if (email.isBlank()) {
            _emailError.value = R.string.error_empty_field
            esValido = false
        } else if (!email.esEmailValido()) {
            _emailError.value = R.string.error_invalid_email
            esValido = false
        }

        if (password.isBlank()) {
            _passwordError.value = R.string.error_empty_field
            esValido = false
        } else if (!password.esPasswordValida()) {
            _passwordError.value = R.string.error_short_password
            esValido = false
        }

        if (passwordRepeat.isBlank()) {
            _repeatPasswordError.value = R.string.error_empty_field
            esValido = false
        } else if (password != passwordRepeat) {
            _repeatPasswordError.value = R.string.error_passwords_mismatch
            esValido = false
        }

        if (!esValido) return

        val nombreCompleto = "${nombre.trim()} ${apellidos.trim()}"
        val nuevoUsuario = FlatmateRepository.registrarUsuario(nombreCompleto, email.trim(), password)

        if (nuevoUsuario != null) {
            _usuarioRegistrado.value = nuevoUsuario
        } else {
            _emailError.value = R.string.error_email_exists
        }
    }
}