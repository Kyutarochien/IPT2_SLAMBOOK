package com.kodego.diangca.ebrahim.myslambook

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.google.android.material.snackbar.Snackbar
import com.kodego.diangca.ebrahim.myslambook.databinding.ActivityMenuBinding
import com.kodego.diangca.ebrahim.myslambook.model.SlamBook
import androidx.activity.result.contract.ActivityResultContracts

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding
    private val slamBooks = ArrayList<SlamBook>()

    // Launcher to receive data from FormActivity
    private val launchForm =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val newSlamBook = data?.getParcelableExtra<SlamBook>("slamBook")

                if (newSlamBook != null) {
                    slamBooks.add(newSlamBook)
                    Snackbar.make(
                        binding.root,
                        "Added: ${newSlamBook.firstName} ${newSlamBook.lastName}",
                        Snackbar.LENGTH_SHORT
                    ).show()
                    updateListPanel() // ✅ works now
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // CREATE button → open FormActivity
        binding.btnCreate.setOnClickListener {
            val nextForm = Intent(this, FormActivity::class.java)
            launchForm.launch(nextForm)
        }

        // LIST toggle button (show/hide)
        var isPanelVisible = false
        binding.btnView.setOnClickListener {
            if (isPanelVisible) {
                binding.listPanel.visibility = View.GONE
                binding.btnView.text = "LIST"
            } else {
                binding.listPanel.visibility = View.VISIBLE
                binding.btnView.text = "HIDE LIST"
            }
            isPanelVisible = !isPanelVisible
        }

        updateListPanel() // ✅ initialize
    }

    // ✅ FIXED FUNCTION
    private fun updateListPanel() {
        val listText = if (slamBooks.isEmpty()) {
            "No entries yet."
        } else {
            slamBooks.joinToString("\n") { "• ${it.firstName} ${it.lastName}" }
        }

        binding.tvList.text = listText
    }
}