package com.kodego.diangca.ebrahim.myslambook

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.kodego.diangca.ebrahim.myslambook.databinding.FragmentFormPageOneBinding
import com.kodego.diangca.ebrahim.myslambook.model.SlamBook
import java.text.SimpleDateFormat
import java.util.*

class FormPageOneFragment : Fragment() {

    private lateinit var binding: FragmentFormPageOneBinding
    private lateinit var slamBook: SlamBook

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        Log.d("ON_RESUME", "RESUME_PAGE_ONE")
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d("ON_ATTACH", "ATTACH_PAGE_ONE")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFormPageOneBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initComponents()
    }

    private fun initComponents() {
        if (arguments != null) {
            slamBook = ((arguments?.getParcelable("slamBooK") as SlamBook?)!!)
            slamBook.printLog()
            restoreField()
        } else {
            slamBook = SlamBook()
        }

        with(binding) {
            btnBack.setOnClickListener { btnBackOnClickListener() }
            btnNext.setOnClickListener { btnNextOnClickListener() }

            binding.dateMonth.prompt = "Please enter Birth Month"
            binding.dateDay.prompt = "Please enter Birth day"
            binding.gender.prompt = "Please enter Gender"
            binding.status.prompt = "Please enter Status"
            contactNo.filters = arrayOf(android.text.InputFilter.LengthFilter(13))

            // ✅ Real-time validation for names
            nickName.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidName(it.toString())) {
                    nickName.error = "Only letters allowed"
                }
            }
            friendCall.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidName(it.toString())) {
                    friendCall.error = "Only letters allowed"
                }
            }
            likeToCall.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidName(it.toString())) {
                    likeToCall.error = "Only letters allowed"
                }
            }
            lastName.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidName(it.toString())) {
                    lastName.error = "Only letters allowed"
                }
            }
            firstName.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidName(it.toString())) {
                    firstName.error = "Only letters allowed"
                }
            }

            // ✅ Real-time validation for PH contact number
            contactNo.addTextChangedListener {
                val errorMsg = getPhoneErrorMessage(it.toString())
                contactNo.error = errorMsg
            }

            // ✅ Real-time validation for email
            emailAdd.addTextChangedListener {
                if (!it.isNullOrEmpty() && !isValidEmail(it.toString())) {
                    emailAdd.error = "Invalid email format (e.g., example@gmail.com)"
                }
            }
        }
    }

    // ✅ Helper function to check valid name input
    private fun isValidName(input: String): Boolean {
        val pattern = "^[a-zA-Z\\s]+$".toRegex()
        return input.matches(pattern)
    }

    // ✅ Helper function to check valid email format
    private fun isValidEmail(email: String): Boolean {
        val emailPattern = android.util.Patterns.EMAIL_ADDRESS
        return emailPattern.matcher(email).matches()
    }

    // ✅ Check valid PH number
    private fun isValidPhilippineNumber(number: String): Boolean {
        val trimmed = number.trim()
        val regex = Regex("^(\\+639|09)\\d{9}$")
        return regex.matches(trimmed)
    }

    // ✅ Return detailed error message
    private fun getPhoneErrorMessage(number: String): String? {
        val trimmed = number.trim()
        return when {
            trimmed.isEmpty() -> "Please enter Contact Number"
            trimmed.startsWith("09") && trimmed.length != 11 ->
                "PH numbers starting with 09 must be 11 digits long"
            trimmed.startsWith("+639") && trimmed.length != 13 ->
                "PH numbers starting with +639 must be 13 characters long"
            !isValidPhilippineNumber(trimmed) ->
                "Please enter a valid Philippine contact number"
            else -> null
        }
    }

    @SuppressLint("SimpleDateFormat")
    private fun restoreField() {
        binding.apply {
            nickName.setText(slamBook.nickName)
            friendCall.setText(slamBook.friendCallMe)
            likeToCall.setText(slamBook.likeToCallMe)
            lastName.setText(slamBook.lastName)
            firstName.setText(slamBook.firstName)

            if (!slamBook.birthDate.isNullOrEmpty()) {
                val arrayMonth = resources.getStringArray(R.array.monthName)
                val arrayDay = resources.getStringArray(R.array.monthDay)
                val birtDate: Date = Date(slamBook.birthDate)

                dateMonth.setSelection(arrayMonth.indexOf(SimpleDateFormat("MMMM").format(birtDate)))
                dateDay.setSelection(arrayDay.indexOf(SimpleDateFormat("dd").format(birtDate)))
                dateYear.setText(SimpleDateFormat("yyyy").format(birtDate))
            }

            if (!slamBook.gender.isNullOrEmpty()) {
                val arrayGender = resources.getStringArray(R.array.gender)
                gender.setSelection(arrayGender.indexOf(slamBook.gender))
            }

            if (!slamBook.status.isNullOrEmpty()) {
                val arrayStatus = resources.getStringArray(R.array.status)
                status.setSelection(arrayStatus.indexOf(slamBook.status))
            }

            emailAdd.setText(slamBook.email)
            contactNo.setText(slamBook.contactNo)
            address.setText(slamBook.address)
        }
    }

    private fun isReadableAddress(address: String): Boolean {
        val regex = Regex("^[a-zA-Z0-9À-ž\\s,.'#-]{5,}$")
        return regex.matches(address)
    }

    private fun btnNextOnClickListener() {
        // ✅ Empty field validation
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

        // ✅ Validate email before proceeding
        val email = binding.emailAdd.text.toString().trim()
        if (!isValidEmail(email)) {
            binding.emailAdd.error = "Invalid email address"
            Snackbar.make(binding.root, "Please enter a valid email (e.g., name@gmail.com)", Snackbar.LENGTH_SHORT).show()
            return
        }

        // ✅ Check valid PH contact number before proceeding
        val contactNumber = binding.contactNo.text.toString().trim()
        val phoneError = getPhoneErrorMessage(contactNumber)
        if (phoneError != null) {
            binding.contactNo.error = phoneError
            Snackbar.make(binding.root, phoneError, Snackbar.LENGTH_SHORT).show()
            return
        }

        // ✅ Validate name fields (no numbers or symbols)
        if (!isValidName(binding.nickName.text.toString()) ||
            !isValidName(binding.friendCall.text.toString()) ||
            !isValidName(binding.likeToCall.text.toString()) ||
            !isValidName(binding.lastName.text.toString()) ||
            !isValidName(binding.firstName.text.toString())
        ) {
            Snackbar.make(binding.root, "Please use letters only for name fields", Snackbar.LENGTH_SHORT).show()
            return
        }

        // ✅ Save valid data
        slamBook.nickName = binding.nickName.text.toString()
        slamBook.friendCallMe = binding.friendCall.text.toString()
        slamBook.likeToCallMe = binding.likeToCall.text.toString()
        slamBook.lastName = binding.lastName.text.toString()
        slamBook.firstName = binding.firstName.text.toString()
        slamBook.birthDate =
            "${binding.dateMonth.selectedItem} ${binding.dateDay.selectedItem}, ${binding.dateYear.text}"
        slamBook.gender = binding.gender.selectedItem.toString()
        slamBook.status = binding.status.selectedItem.toString()
        slamBook.email = email
        slamBook.contactNo = binding.contactNo.text.toString()
        slamBook.address = binding.address.text.toString()

        Log.d("FORM 1", "Form 1 completed successfully")

        val bundle = Bundle()
        bundle.putParcelable("slamBooK", slamBook)
        findNavController().navigate(R.id.action_formPageOneFragment_to_formPageTwoFragment, bundle)
    }

    private fun btnBackOnClickListener() {
        // handle back if needed
    }
}
