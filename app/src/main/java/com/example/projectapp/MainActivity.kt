package com.example.projectapp

import com.example.projectapp.R
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var name: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var confirmPassword: EditText

    private lateinit var genderGroup: RadioGroup
    private lateinit var hobby1: CheckBox
    private lateinit var hobby2: CheckBox
    private lateinit var hobby3: CheckBox

    private lateinit var spinner: Spinner
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initView()
        setupSpinner()
        setupAction()
    }

    private fun initView() {
        name = findViewById(R.id.etName)
        email = findViewById(R.id.etEmail)
        password = findViewById(R.id.etPassword)
        confirmPassword = findViewById(R.id.etConfirmPassword)

        genderGroup = findViewById(R.id.genderGroup)

        hobby1 = findViewById(R.id.cb1)
        hobby2 = findViewById(R.id.cb2)
        hobby3 = findViewById(R.id.cb3)

        spinner = findViewById(R.id.spinner)
        btnSubmit = findViewById(R.id.btnSubmit)
    }

    private fun setupSpinner() {
        val data = arrayOf("Jakarta", "Bandung", "Surabaya", "Medan")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, data)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun setupAction() {

        btnSubmit.setOnLongClickListener {
            Toast.makeText(this, "Long Press Detected!", Toast.LENGTH_SHORT).show()
            true
        }

        btnSubmit.setOnClickListener {
            if (validateForm()) {
                showDialog()
            }
        }
    }

    private fun validateForm(): Boolean {

        if (name.text.toString().isEmpty()) {
            name.error = "Nama wajib diisi"
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.text.toString()).matches()) {
            email.error = "Email tidak valid"
            return false
        }

        if (password.text.toString().length < 6) {
            password.error = "Minimal 6 karakter"
            return false
        }

        if (password.text.toString() != confirmPassword.text.toString()) {
            confirmPassword.error = "Password tidak sama"
            return false
        }

        if (genderGroup.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Pilih gender!", Toast.LENGTH_SHORT).show()
            return false
        }

        val hobbyCount =
            (if (hobby1.isChecked) 1 else 0) +
                    (if (hobby2.isChecked) 1 else 0) +
                    (if (hobby3.isChecked) 1 else 0)

        if (hobbyCount < 1) {
            Toast.makeText(this, "Pilih minimal 1 hobi!", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun showDialog() {

        val selectedId = genderGroup.checkedRadioButtonId
        val gender = findViewById<RadioButton>(selectedId).text.toString()

        val hobbies = mutableListOf<String>()
        if (hobby1.isChecked) hobbies.add(hobby1.text.toString())
        if (hobby2.isChecked) hobbies.add(hobby2.text.toString())
        if (hobby3.isChecked) hobbies.add(hobby3.text.toString())

        val kota = spinner.selectedItem.toString()

        val message = """
            Nama: ${name.text}
            Email: ${email.text}
            Gender: $gender
            Hobi: ${hobbies.joinToString(", ")}
            Kota: $kota
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Konfirmasi")
            .setMessage(message)
            .setPositiveButton("Submit") { _, _ ->
                val intent = Intent(this, HomeActivity::class.java)

                // kirim data nama
                intent.putExtra("NAMA_USER", name.text.toString())

                startActivity(intent)
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}