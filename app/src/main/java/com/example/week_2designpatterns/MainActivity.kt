package com.example.week_2designpatterns



import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), LoginView {

    private lateinit var controller: LoginController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)

        val model = LoginModel()
        controller = LoginController(model, this)

        loginBtn.setOnClickListener {
            controller.onLoginButtonClicked(
                username.text.toString(),
                password.text.toString()
            )
        }
    }

    override fun showSuccessMessage() {
        Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
    }

    override fun showErrorMessage() {
        Toast.makeText(this, "Invalid Credentials!", Toast.LENGTH_SHORT).show()
    }
}