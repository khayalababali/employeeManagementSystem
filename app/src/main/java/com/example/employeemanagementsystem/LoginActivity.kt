package com.example.employeemanagementsystem

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.employeemanagementsystem.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private var loginType: String = "staff"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnStaff.setOnClickListener {
            loginType = "staff"
            setLoginTypeUI()
        }

        binding.btnAdmin.setOnClickListener {
            loginType = "admin"
            setLoginTypeUI()
        }

        setLoginTypeUI()

        binding.btnLogin.setOnClickListener {
            val email = binding.inputEmail.text.toString().trim()
            val pw = binding.inputPw.text.toString().trim()

            if (email.isEmpty() || pw.isEmpty()) {
                Toast.makeText(this, "이메일과 비밀번호를 입력하세요.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 관리자 로그인
            if (loginType == "admin" &&
                email == "admin@company.com" &&
                pw == "admin123"
            ) {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                return@setOnClickListener
            }

            // 직원 로그인
            if (loginType == "staff" &&
                email == "minsu.kim@company.com" &&
                pw == "password123"
            ) {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                return@setOnClickListener
            }

            Toast.makeText(this, "로그인 실패. 정보를 확인해주세요.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setLoginTypeUI() {
        if (loginType == "staff") {
            binding.btnStaff.setBackgroundResource(R.drawable.login_type_selected)
            binding.btnAdmin.setBackgroundResource(R.drawable.login_type_unselected)
        } else {
            binding.btnAdmin.setBackgroundResource(R.drawable.login_type_selected)
            binding.btnStaff.setBackgroundResource(R.drawable.login_type_unselected)
        }
    }
}
