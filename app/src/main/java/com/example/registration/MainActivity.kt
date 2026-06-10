package com.example.registration

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.registration.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPreferences: SharedPreferences

    companion object {
        const val PREFS_NAME = "RegistrationPrefs"
        const val KEY_EMAIL = "email"
        const val KEY_FIRST_NAME = "first_name"
        const val KEY_LAST_NAME = "last_name"
        const val KEY_IS_REGISTERED = "is_registered"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        // Восстанавливаем данные при повторном запуске
        val isRegistered = sharedPreferences.getBoolean(KEY_IS_REGISTERED, false)
        if (isRegistered) {
            // Меняем кнопку на "Login" и заполняем поля
            binding.btnRegister.text = getString(R.string.btn_login)
            binding.etEmail.setText(sharedPreferences.getString(KEY_EMAIL, ""))
            binding.etFirstName.setText(sharedPreferences.getString(KEY_FIRST_NAME, ""))
            binding.etLastName.setText(sharedPreferences.getString(KEY_LAST_NAME, ""))
        } else {
            binding.btnRegister.text = getString(R.string.btn_registration)
        }

        binding.btnRegister.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val firstName = binding.etFirstName.text.toString().trim()
            val lastName = binding.etLastName.text.toString().trim()

            if (email.isEmpty()) {
                binding.etEmail.error = getString(R.string.error_empty_email)
                return@setOnClickListener
            }
            if (firstName.isEmpty()) {
                binding.etFirstName.error = getString(R.string.error_empty_firstname)
                return@setOnClickListener
            }
            if (lastName.isEmpty()) {
                binding.etLastName.error = getString(R.string.error_empty_lastname)
                return@setOnClickListener
            }

            // Сохраняем данные в SharedPreferences
            sharedPreferences.edit().apply {
                putString(KEY_EMAIL, email)
                putString(KEY_FIRST_NAME, firstName)
                putString(KEY_LAST_NAME, lastName)
                putBoolean(KEY_IS_REGISTERED, true)
                apply()
            }

            // Явный вызов второй Activity с передачей данных
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra(KEY_EMAIL, email)
                putExtra(KEY_FIRST_NAME, firstName)
                putExtra(KEY_LAST_NAME, lastName)
            }
            startActivity(intent)
        }
    }
}
