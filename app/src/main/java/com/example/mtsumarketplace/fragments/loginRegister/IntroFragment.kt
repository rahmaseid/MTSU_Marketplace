package com.example.mtsumarketplace.fragments.loginRegister
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.example.mtsumarketplace.R
import android.view.View
import androidx.navigation.fragment.findNavController
import androidx.appcompat.widget.AppCompatButton

class IntroFragment: Fragment(R.layout.fragment_intro){

    override fun onViewCreated(view: View, savedInstance: Bundle?){
        super.onViewCreated(view, savedInstance)

        val startButton = view.findViewById<AppCompatButton>(R.id.ButtonStart)

        startButton.setOnClickListener {
            findNavController().navigate(R.id.action_introFragment_to_accOptFragment)
        }
    }

}