package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUsername = findViewById(R.id.et_username)
        etPassword = findViewById(R.id.et_password)
        btnLogin = findViewById(R.id.btn_login)
        tvResult = findViewById(R.id.tv_result)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            // Validate empty fields
            if (Validation.isEmpty(username) || Validation.isEmpty(password)) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check credentials
            if (Validation.areCredentialsValid(username, password)) {
                // Success
                tvResult.text = "Welcome, $username!"
                tvResult.visibility = View.VISIBLE
                etUsername.visibility = View.GONE
                etPassword.visibility = View.GONE
                btnLogin.visibility = View.GONE
            } else {
                // Failure
                Toast.makeText(this, "Invalid username or password.", Toast.LENGTH_SHORT).show()
                etPassword.text.clear()
            }
        }
    }
}