package ru.zatsoft.b1000kurses.activity

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ru.zatsoft.b1000kurses.R
import ru.zatsoft.b1000kurses.databinding.FragmentEnterBinding
import androidx.core.net.toUri

class EnterFragment: Fragment() {
    lateinit var binding: FragmentEnterBinding
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z0-9.-]+\$"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentEnterBinding.inflate(
            inflater,
            container,
            false
        )
        with(binding) {

            btnEnter.setOnClickListener {
                if (!etEmail.text.toString().isEmail() || etPassword.text.trim().isEmpty()) {
                    Toast.makeText(context, "Invalid email or empty password", Toast.LENGTH_LONG)
                    .show()
                } else {
                   findNavController().navigate(R.id.action_enterFragment_to_mainFragment)
            }
            }

            btnVk.setOnClickListener {
                val url = "https://vk.com/"
                val intentVK = Intent(Intent.ACTION_VIEW, url.toUri())
                startActivity(intentVK)
            }

            btnOk.setOnClickListener {
                val url = "https://ok.com/"
                val intentOK = Intent(Intent.ACTION_VIEW, url.toUri())
                startActivity(intentOK)
            }
        }
        return binding.root
    }

    fun String.isEmail() : Boolean {
        println("isEmail $this")
        return this.matches(emailRegex.toRegex())
    }
}
