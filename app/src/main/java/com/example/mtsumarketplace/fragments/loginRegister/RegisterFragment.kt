package com.example.mtsumarketplace.fragments.loginRegister

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import com.example.mtsumarketplace.R
import android.content.Intent
import com.example.mtsumarketplace.activities.HomeActivity
import com.google.android.material.button.MaterialButton

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private val mtsuEmailRegex = Regex(
        pattern = "^[A-Za-z0-9._%+-]+@mtmail\\.mtsu\\.edu$",
        options = setOf(RegexOption.IGNORE_CASE)
    )

    private fun isMtsuEmail(email: String): Boolean {
        return mtsuEmailRegex.matches(email.trim())
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val inputEmail = view.findViewById<EditText>(R.id.RegisterEmail)
        val registerButton = view.findViewById<AppCompatButton>(R.id.buttonLogin)

        registerButton.setOnClickListener {
            val email = inputEmail.text.toString()

            if (!isMtsuEmail(email)) {
                Toast.makeText(requireContext(), "Please enter your valid MTSU email.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Supabase signup logic here
            // supabase.auth.signUp(email, password) or sendOtpTo(email)

            // Launch Compose UI
            val intent = Intent(requireContext(), HomeActivity::class.java)
            startActivity(intent)
        }






        }
    }
