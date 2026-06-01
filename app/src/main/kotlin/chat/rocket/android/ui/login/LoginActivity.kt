package chat.rocket.android.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import android.view.View
import chat.rocket.android.R
import chat.rocket.android.ui.rooms.RoomsActivity

/**
 * Login Activity - First screen when user opens the app
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        initializeViews()
        setupListeners()
    }

    private fun initializeViews() {
        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginButton = findViewById(R.id.login_button)
        progressBar = findViewById(R.id.progress_bar)
    }

    private fun setupListeners() {
        loginButton.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (validateInputs(username, password)) {
                handleLogin(username, password)
            }
        }
    }

    private fun validateInputs(username: String, password: String): Boolean {
        return when {
            username.isEmpty() -> {
                usernameInput.error = "Username cannot be empty"
                false
            }
            password.isEmpty() -> {
                passwordInput.error = "Password cannot be empty"
                false
            }
            else -> true
        }
    }

    private fun handleLogin(username: String, password: String) {
        progressBar.visibility = View.VISIBLE
        loginButton.isEnabled = false

        // TODO: Implement actual login with API call
        // For now, just navigate to rooms after a delay
        progressBar.postDelayed({
            navigateToRooms()
        }, 1500)
    }

    private fun navigateToRooms() {
        progressBar.visibility = View.GONE
        val intent = Intent(this, RoomsActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        progressBar.visibility = View.GONE
        loginButton.isEnabled = true
    }
}
