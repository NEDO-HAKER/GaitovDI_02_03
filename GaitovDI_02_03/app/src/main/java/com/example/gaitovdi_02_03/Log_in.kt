package com.example.gaitovdi_02_03

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Log_in : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.log_in, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPreferences = requireContext().getSharedPreferences("SP2", Context.MODE_PRIVATE)
        val button = view.findViewById<Button>(R.id.appCompatButton)
        val email = view.findViewById<EditText>(R.id.editText)
        val password = view.findViewById<EditText>(R.id.editText2)

        button.setOnClickListener {
            val emailText = email.text.toString()
            val passText = password.text.toString()

            if (emailText.isEmpty() || passText.isEmpty()) {
                AlertDialog.Builder(requireContext())
                    .setTitle("Ошибка")
                    .setMessage("Поля не должны быть пустыми")
                    .setPositiveButton("ОК", null)
                    .show()
                return@setOnClickListener
            }

            val savedEmail = sharedPreferences.getString("email", null)
            val savedPass = sharedPreferences.getString("pass", null)

            if (savedEmail == null) {
                sharedPreferences.edit().apply {
                    putString("email", emailText)
                    putString("pass", passText)
                    apply()
                }

                val bundle = Bundle()
                bundle.putString("name", "")
                bundle.putString("message", "")
                bundle.putInt("image", R.drawable.first)
                findNavController().navigate(R.id.action_login_to_form, bundle)
            } else {
                if (emailText == savedEmail && passText == savedPass) {
                    val bundle = Bundle()
                    bundle.putString("name", "")
                    bundle.putString("message", "")
                    bundle.putInt("image", R.drawable.first)
                    findNavController().navigate(R.id.action_login_to_form, bundle)
                } else {
                    AlertDialog.Builder(requireContext())
                        .setTitle("Ошибка")
                        .setMessage("Неверный логин или пароль")
                        .setPositiveButton("ОК", null)
                        .show()
                }
            }
        }
    }
}