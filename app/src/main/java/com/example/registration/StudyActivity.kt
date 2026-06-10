package com.example.registration

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.registration.databinding.ActivityStudyBinding

class StudyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudyBinding

    companion object {
        const val KEY_COURSE = "course"
        const val KEY_SPECIALTY = "specialty"
        const val KEY_GROUP = "group"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnOk.setOnClickListener {
            val course = binding.etCourse.text.toString().trim()
            val specialty = binding.etSpecialty.text.toString().trim()
            val group = binding.etGroup.text.toString().trim()

            if (course.isEmpty()) {
                binding.etCourse.error = getString(R.string.error_empty_course)
                return@setOnClickListener
            }
            if (specialty.isEmpty()) {
                binding.etSpecialty.error = getString(R.string.error_empty_specialty)
                return@setOnClickListener
            }
            if (group.isEmpty()) {
                binding.etGroup.error = getString(R.string.error_empty_group)
                return@setOnClickListener
            }

            // Возвращаем данные во вторую Activity
            val resultIntent = Intent().apply {
                putExtra(KEY_COURSE, course)
                putExtra(KEY_SPECIALTY, specialty)
                putExtra(KEY_GROUP, group)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
