package com.example.zd7_v3_vysotskiy

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            val prefs = getSharedPreferences("user_settings", MODE_PRIVATE)
            if (prefs.getBoolean("logged_in", false)) {
                open(HomeFragment(), false)
            } else {
                open(AuthFragment(), false)
            }
        }
    }

    fun open(fragment: Fragment, addToBackStack: Boolean = true) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
        if (addToBackStack) transaction.addToBackStack(null)
        transaction.commit()
    }

    fun openHome() {
        supportFragmentManager.popBackStack(
            null,
            androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE
        )
        open(HomeFragment(), false)
    }

    fun logout() {
        getSharedPreferences("user_settings", MODE_PRIVATE)
            .edit().clear().apply()
        supportFragmentManager.popBackStack(
            null,
            androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE
        )
        open(AuthFragment(), false)
    }
}
