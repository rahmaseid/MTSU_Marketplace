package com.example.mtsumarketplace.fragments.loginRegister
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.example.mtsumarketplace.R
import android.view.View
import androidx.navigation.fragment.findNavController
import androidx.appcompat.widget.AppCompatButton

class AccountOptionsFragment: Fragment(R.layout.fragment_account_options){

    override fun onViewCreated(view: View, savedInstance: Bundle?){
        super.onViewCreated(view, savedInstance)

        val registerButton = view.findViewById<AppCompatButton>(R.id.ButtonRegisterAccount)
        val loginButton = view.findViewById<AppCompatButton>(R.id.ButtonLoginAccount)

        registerButton.setOnClickListener {
            findNavController().navigate(R.id.action_accOptFragment_to_registerFragment)
        }

        loginButton.setOnClickListener {
            findNavController().navigate(R.id.action_accOptFragment_to_loginFragment)
        }
    }
}