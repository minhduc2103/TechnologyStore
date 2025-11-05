package com.example.technologystore.Activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import com.example.technologystore.R
import com.example.technologystore.ViewModel.AuthViewModel
import com.example.technologystore.ViewModel.MainViewModel
import com.example.technologystore.databinding.ActivitySignupBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : BaseActivity() {
    private lateinit var binding : ActivitySignupBinding
    private val authViewModel = AuthViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
            val email = binding.edtEmail.text.toString().trim()
            val password = binding.edtPassword.text.toString().trim()
            val name = binding.edtName.text.toString()
            val isValid = isInputValid(email, password, name)
            if(isValid) {
                authViewModel.register(email, password, name)
            }
        }

        authViewModel.registerStatus.observe(this){ success ->
            if(success){
                Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        binding.tvAlreadyAccount.setOnClickListener{
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun isInputValid(
        email: String,
        password: String,
        name: String,
    ): Boolean {

        if (email.isEmpty() || password.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin.", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Email không hợp lệ.", Toast.LENGTH_SHORT).show()
            return false
        }
        val regex = "^[a-zA-Z0-9_]+$".toRegex()
        if (!regex.matches(password) && password.length < 6) {
            Toast.makeText(this, "Mật khẩu phải có ít nhất 6 ký tự.", Toast.LENGTH_SHORT).show()
            return false
        }

        if (name.length < 2) {
            Toast.makeText(this, "Tên phải có ít nhất 2 ký tự.", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}