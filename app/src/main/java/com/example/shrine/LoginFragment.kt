package com.example.shrine

import android.os.Bundle
import android.text.Editable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Fragment representing the login screen for Shrine.
 */
class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.shr_login_fragment, container, false)

        // Find views by their IDs
        val passwordTextInput = view.findViewById<TextInputLayout>(R.id.password_text_input)
        val passwordEditText = view.findViewById<TextInputEditText>(R.id.password_edit_text)
        val nextButton = view.findViewById<MaterialButton>(R.id.next_button)

        //Set an error if the password is less than 8 characters.
        nextButton.setOnClickListener({
            if (!isPasswordValid(passwordEditText.text!!)) {
                passwordTextInput.error = getString(R.string.shr_error_password)
            } else {
                // Clear the error.
                passwordTextInput.error = null
                (activity as NavigationHost).navigateTo(ProductGridFragment(), false)
            }

        })

        //Clear the error once more than 8 characters are typed.
        passwordEditText.setOnKeyListener({ _, _, _ ->
            if (isPasswordValid(passwordEditText.text!!)) {
                // Clear the error.
                passwordTextInput.error = null
            }
            false
        })
        return view
    }

    // Snippet from "Navigate to the next Fragment" section goes here.

    // "isPasswordValid" from "Navigate to the next Fragment" section method goes here
    private fun isPasswordValid(text: Editable?): Boolean {
        return text != null && text.length >= 8
    }
}
