package com.example.flatmatehub

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels

/**
 * Fragment para registrar una cuenta nueva en la app.
 * Observa los [androidx.lifecycle.LiveData] de [RegisterViewModel] para mostrar
 * errores de validación en tiempo real y navegar a [BienvenidaFlatmate] al completarse.
 */
class RegisterFragment : Fragment() {

    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.et_name)
        val etSurname = view.findViewById<EditText>(R.id.et_surname)
        val etPhone = view.findViewById<EditText>(R.id.et_phone)
        val etEmail = view.findViewById<EditText>(R.id.et_email)
        val etPassword = view.findViewById<EditText>(R.id.et_password)
        val etPasswordRepeat = view.findViewById<EditText>(R.id.et_password_repeat)
        val btnDoRegister = view.findViewById<Button>(R.id.btn_do_register)
        val tvGoLogin = view.findViewById<TextView>(R.id.tv_go_login)

        viewModel.nameError.observe(viewLifecycleOwner) { errorResId ->
            etName.error = errorResId?.let { getString(it) }
        }

        viewModel.surnameError.observe(viewLifecycleOwner) { errorResId ->
            etSurname.error = errorResId?.let { getString(it) }
        }

        viewModel.phoneError.observe(viewLifecycleOwner) { errorResId ->
            etPhone.error = errorResId?.let { getString(it) }
        }

        viewModel.emailError.observe(viewLifecycleOwner) { errorResId ->
            etEmail.error = errorResId?.let { getString(it) }
        }

        viewModel.passwordError.observe(viewLifecycleOwner) { errorResId ->
            etPassword.error = errorResId?.let { getString(it) }
        }

        viewModel.repeatPasswordError.observe(viewLifecycleOwner) { errorResId ->
            etPasswordRepeat.error = errorResId?.let { getString(it) }
        }

        viewModel.usuarioRegistrado.observe(viewLifecycleOwner) { nuevoUsuario ->
            if (nuevoUsuario != null) {
                Toast.makeText(requireContext(), "Cuenta creada para ${nuevoUsuario.nombre}", Toast.LENGTH_SHORT).show()
                startActivity(Intent(requireContext(), BienvenidaFlatmate::class.java))
                requireActivity().finish()
            }
        }

        tvGoLogin.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoginFragment())
                .commit()
        }

        btnDoRegister.setOnClickListener {
            viewModel.registrarUsuario(
                nombre = etName.text.toString(),
                apellidos = etSurname.text.toString(),
                telefono = etPhone.text.toString(),
                email = etEmail.text.toString(),
                password = etPassword.text.toString(),
                passwordRepeat = etPasswordRepeat.text.toString()
            )
        }
    }
}