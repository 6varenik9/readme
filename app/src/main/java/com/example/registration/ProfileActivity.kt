package com.example.registration

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.registration.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    companion object {
        const val REQUEST_CODE_STUDY = 1001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Получаем данные от первой Activity
        val email = intent.getStringExtra(MainActivity.KEY_EMAIL) ?: ""
        val firstName = intent.getStringExtra(MainActivity.KEY_FIRST_NAME) ?: ""
        val lastName = intent.getStringExtra(MainActivity.KEY_LAST_NAME) ?: ""

        // Отображаем данные
        binding.tvFullName.text = "$firstName $lastName"
        binding.tvEmail.text = email

        binding.btnNextActivity.setOnClickListener {
            val intent = Intent(this, StudyActivity::class.java)
            startActivityForResult(intent, REQUEST_CODE_STUDY)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_STUDY && resultCode == RESULT_OK && data != null) {
            val course = data.getStringExtra(StudyActivity.KEY_COURSE) ?: ""
            val specialty = data.getStringExtra(StudyActivity.KEY_SPECIALTY) ?: ""
            val group = data.getStringExtra(StudyActivity.KEY_GROUP) ?: ""

            // Отображаем данные из третьей Activity
            binding.tvStudyInfo.text = getString(R.string.study_info_format, course, specialty, group)
        }
    }
}
