package com.example.mtsumarketplace.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mtsumarketplace.ui.elements.NavigationBar
import com.example.mtsumarketplace.fragments.loginRegister.LoginFragment

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NavigationBar(
                onSignOut = {
                    // Navigate back to login activity
                    val intent = Intent(this, LoginSignUpActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}
