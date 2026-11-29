package com.example.flatmatehub
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
/**
 * ViewModel para la pantalla de inicio de sesión ([LoginFragment]).
 * Separa la lógica de validación y autenticación de la interfaz de usuario,
 * conservando el estado ante cambios de configuración (como rotar la pantalla).
 */
class LoginViewModel : ViewModel() {
    private val _emailError = MutableLiveData<Int?>(null)
    /** Error de validación del campo correo electrónico (ID de recurso String o `null`). */
    val emailError: LiveData<Int?> get() = _emailError

    private val _passwordError = MutableLiveData<Int?>(null)
    /** Error de validación del campo contraseña (ID de recurso String o `null`). */
    val passwordError: LiveData<Int?> get() = _passwordError

    private val _loginErrorGeneral = MutableLiveData<Int?>(null)
    /** Mensaje de error si las credenciales no coinciden en [FlatmateRepository]. */
    val loginErrorGeneral: LiveData<Int?> get() = _loginErrorGeneral

    private val _usuarioAutenticado = MutableLiveData<Usuario?>(null)
    /** Emite el [Usuario] cuando el inicio de sesión tiene éxito para disparar la navegación. */
    val usuarioAutenticado: LiveData<Usuario?> get() = _usuarioAutenticado

    /**
     * Valida el formato del email y la longitud de la contraseña antes de consultar
     * [FlatmateRepository.iniciarSesion].
     *
     * @param email Correo electrónico escrito por el usuario.
     * @param password Contraseña escrita por el usuario.
     */
    fun iniciarSesion(email: String, password: String) {
        _emailError.value = null
        _passwordError.value = null
        _loginErrorGeneral.value = null

        var esValido = true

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

        if (!esValido) return

        val usuario = FlatmateRepository.iniciarSesion(email.trim(), password.trim())
        if (usuario != null) {
            _usuarioAutenticado.value = usuario
        } else {
            _loginErrorGeneral.value = R.string.error_login_failed
        }
    }
}