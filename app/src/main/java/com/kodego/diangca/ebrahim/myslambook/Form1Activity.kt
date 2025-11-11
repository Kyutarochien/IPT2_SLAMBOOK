package com.kodego.diangca.ebrahim.myslambook

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import com.google.android.material.snackbar.Snackbar
import com.kodego.diangca.ebrahim.myslambook.databinding.ActivityForm1Binding
import com.kodego.diangca.ebrahim.myslambook.model.SlamBook

class Form1Activity : AppCompatActivity() {

    private lateinit var binding: ActivityForm1Binding
    private lateinit var slamBook: SlamBook

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForm1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize slamBook from intent or create new instance
        slamBook = if (intent?.hasExtra("slamBooK") == true) {
            intent.extras?.getSerializable("slamBooK") as SlamBook
        } else {
            SlamBook()
        }

        binding.btnBack.setOnClickListener {
            btnBackOnClickListener()
        }

        binding.btnNext.setOnClickListener {
            btnNextOnClickListener()
        }
    }

    private fun btnNextOnClickListener() {
        // Validate all fields
        if (binding.nickName.text.isNullOrEmpty() ||
            binding.friendCall.text.isNullOrEmpty() ||
            binding.likeToCall.text.isNullOrEmpty() ||
            binding.lastName.text.isNullOrEmpty() ||
            binding.firstName.text.isNullOrEmpty() ||
            binding.dateMonth.selectedItemPosition == 0 ||
            binding.dateDay.selectedItemPosition == 0 ||
            binding.dateYear.text.isNullOrEmpty() ||
            binding.gender.selectedItemPosition == 0 ||
            binding.status.selectedItemPosition == 0 ||
            binding.emailAdd.text.isNullOrEmpty() ||
            binding.contactNo.text.isNullOrEmpty() ||
            binding.address.text.isNullOrEmpty()
        ) {
            Snackbar.make(binding.root, "Please check empty fields", Snackbar.LENGTH_SHORT).show()
            return
        }

        // Assign values to slamBook object
        slamBook.nickName = binding.nickName.text.toString().trim()
        slamBook.friendCallMe = binding.friendCall.text.toString().trim()
        slamBook.likeToCallMe = binding.likeToCall.text.toString().trim()
        slamBook.lastName = binding.lastName.text.toString().trim()
        slamBook.firstName = binding.firstName.text.toString().trim()
        slamBook.birthDate = "${binding.dateYear.text}-${binding.dateMonth.selectedItem}-${binding.dateDay.selectedItem}"
        slamBook.gender = binding.gender.selectedItem.toString()
        slamBook.status = binding.status.selectedItem.toString()
        slamBook.email = binding.emailAdd.text.toString().trim()
        slamBook.contactNo = binding.contactNo.text.toString().trim()
        slamBook.address = binding.address.text.toString().trim()

        Log.d(
            "FORM 1",
            "Hi ${slamBook.firstName} ${slamBook.lastName}! Please complete the following fields. Thank you!"
        )

        // Navigate to Form2Activity
        val nextForm = Intent(this, Form2Activity::class.java)
        nextForm.putExtra("slamBooK", slamBook)
        startActivity(nextForm)
        finish()
    }

    private fun btnBackOnClickListener() {
        val intent = Intent(this, MenuActivity::class.java)
        startActivity(intent)
        finish()
    }
}