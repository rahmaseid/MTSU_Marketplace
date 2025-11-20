package com.example.mtsumarketplace.fragments.loginRegister

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.mtsumarketplace.R
import com.example.mtsumarketplace.activities.HomeActivity
import kotlinx.coroutines.launch

class LoginFragment : Fragment(R.layout.fragment_login) {

    private val mtsuEmailRegex = Regex(
        pattern = "^[A-Za-z0-9._%+-]+@mtmail\\.mtsu\\.edu$",
        options = setOf(RegexOption.IGNORE_CASE)
    )

    private fun isMtsuEmail(email: String): Boolean {
        return mtsuEmailRegex.matches(email.trim())
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailInput = view.findViewById<EditText>(R.id.EmailLogin)
        val passwordInput = view.findViewById<EditText>(R.id.PasswordLogin)
        val loginButton = view.findViewById<AppCompatButton>(R.id.buttonLogin)

        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            // Basic validations
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in email and password.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!isMtsuEmail(email)) {
                Toast.makeText(
                    requireContext(),
                    "Please enter your valid MTSU email.",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // call Supabase login here when ready.
            lifecycleScope.launch {
                try {
                    Toast.makeText(requireContext(), "Logging in...", Toast.LENGTH_SHORT).show()

                    val intent = Intent(requireContext(), HomeActivity::class.java)
                    startActivity(intent)
                    requireActivity().finish()

                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Login failed: ${e.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}