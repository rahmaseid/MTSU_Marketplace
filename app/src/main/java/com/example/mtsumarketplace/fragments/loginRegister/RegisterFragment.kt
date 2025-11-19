package com.example.mtsumarketplace.fragments.loginRegister

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import com.example.mtsumarketplace.R
import android.content.Intent
import androidx.lifecycle.lifecycleScope
import com.example.mtsumarketplace.activities.HomeActivity
import kotlinx.coroutines.launch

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

        val firstNameInput = view.findViewById<EditText>(R.id.RegisterFirstName)
        val lastNameInput = view.findViewById<EditText>(R.id.RegisterLastName)
        val emailInput = view.findViewById<EditText>(R.id.RegisterEmail)
        val passwordInput = view.findViewById<EditText>(R.id.RegisterPassword)
        val registerButton = view.findViewById<AppCompatButton>(R.id.buttonLogin)

        registerButton.setOnClickListener {
            val firstName = firstNameInput.text.toString().trim()
            val lastName = lastNameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            // Basic validations
            if (firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields.", Toast.LENGTH_SHORT).show()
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

            // call Supabase registration here when ready.
            lifecycleScope.launch {
                try {
                    Toast.makeText(requireContext(), "Registering...", Toast.LENGTH_SHORT).show()

                    val intent = Intent(requireContext(), HomeActivity::class.java)
                    startActivity(intent)
                    requireActivity().finish()

                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Registration failed: ${e.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
