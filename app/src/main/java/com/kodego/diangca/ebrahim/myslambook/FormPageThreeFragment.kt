package com.kodego.diangca.ebrahim.myslambook

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.kodego.diangca.ebrahim.myslambook.databinding.FragmentFormPageThreeBinding
import com.kodego.diangca.ebrahim.myslambook.model.SlamBook

class FormPageThreeFragment : Fragment() {

    private lateinit var binding: FragmentFormPageThreeBinding
    private lateinit var slamBook: SlamBook

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFormPageThreeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initComponents()
    }

    private fun initComponents() {
        slamBook = arguments?.getParcelable("slamBooK") ?: SlamBook()

        with(binding) {
            btnBack.setOnClickListener { btnBackOnClickListener() }
            btnSave.setOnClickListener { btnSaveOnClickListener() }
        }
    }

    private fun btnSaveOnClickListener() {
        // ✅ Example of setting additional data from inputs if needed
        // slamBook.hobby = binding.etHobby.text.toString()

        Snackbar.make(binding.root, "Form Saved Successfully!", Snackbar.LENGTH_SHORT).show()

        // ✅ Send the SlamBook entry back to MenuActivity
        val intent = Intent()
        intent.putExtra("slamBook", slamBook)
        requireActivity().setResult(Activity.RESULT_OK, intent)
        requireActivity().finish()  // Close FormActivity and go back to MenuActivity
    }

    private fun btnBackOnClickListener() {
        val bundle = Bundle()
        bundle.putParcelable("slamBooK", slamBook)
        findNavController().navigate(
            R.id.action_formPageThreeFragment_to_formPageTwoFragment,
            bundle
        )
    }
}
