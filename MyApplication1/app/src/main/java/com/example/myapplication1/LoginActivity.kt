package com.example.myapplication1

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication1.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Si déjà connecté → aller directement à la carte
        if (TokenManager.isLoggedIn(this)) {
            navigateToMap()
            return
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnLogin.setOnClickListener {
            if (validateInputs()) {
                login()
            }
        }
    }

    private fun login() {
        val email    = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()

        // Affiche loading
        binding.btnLogin.isEnabled     = false
        binding.progressBar.visibility = View.VISIBLE
        binding.tvError.visibility     = View.GONE

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.login(
                    LoginRequest(email = email, password = password)
                )

                if (response.isSuccessful && response.body() != null) {
                    val loginData = response.body()!!

                    // ✅ Sauvegarde token + données utilisateur
                    TokenManager.saveAuth(this@LoginActivity, loginData)

                    // ✅ Navigue vers la carte
                    navigateToMap()

                } else {
                    showError("Email ou mot de passe incorrect")
                }

            } catch (e: Exception) {
                showError("Erreur réseau : ${e.message}")
            } finally {
                binding.btnLogin.isEnabled     = true
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true
        val email    = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()

        if (email.isEmpty()) {
            binding.emailLayout.error = "Email requis"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailLayout.error = "Email invalide"
            isValid = false
        } else {
            binding.emailLayout.error = null
        }

        if (password.isEmpty()) {
            binding.passwordLayout.error = "Mot de passe requis"
            isValid = false
        } else if (password.length < 6) {
            binding.passwordLayout.error = "Min 6 caractères"
            isValid = false
        } else {
            binding.passwordLayout.error = null
        }

        return isValid
    }

    private fun showError(message: String) {
        binding.tvError.text       = message
        binding.tvError.visibility = View.VISIBLE
    }

    private fun navigateToMap() {
        startActivity(Intent(this, MapActivity::class.java))
        finish()
    }
}