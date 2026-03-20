package com.galaxy.interviewtest.ui.login

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

import com.galaxy.interviewtest.R
import com.galaxy.interviewtest.ui.home.HomeScreenFragment

class LoginFragment : Fragment() {

    companion object {
        fun newInstance() = LoginFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_app_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        bindingLayout()
    }

    private fun bindingLayout() {
        // Use viewbinding here
        val emailInput = activity?.findViewById<EditText>(R.id.email_edit_text)
        val passwordInput = activity?.findViewById<EditText>(R.id.password_edit_text)
        activity?.findViewById<Button>(R.id.login_btn)?.apply {
            setOnClickListener { validateFields(emailInput, passwordInput) }
        }
    }

    private fun validateFields(emailInput: EditText?, passwordInput: EditText?) {
        // Put this validation functions in a ViewModel
        if (isEmailValid(emailInput?.text.toString()).not()) {
            Toast.makeText(requireContext(), "Wrong email", Toast.LENGTH_LONG).show()
            return
        }

        if (isPasswordValid(passwordInput?.text.toString()).not()) {
            Toast.makeText(requireContext(), "Wrong password", Toast.LENGTH_LONG).show()
            return
        }

        //Navigate with navigation component in real app
        activity?.supportFragmentManager?.beginTransaction()
            ?.replace(R.id.container, HomeScreenFragment.newInstance())
            ?.commitNow()
    }

    private fun isEmailValid(email: String): Boolean {
        return email.equals("email@domain.com")
    }

    private fun isPasswordValid(password: String): Boolean {
        return password.equals("password")
    }
}