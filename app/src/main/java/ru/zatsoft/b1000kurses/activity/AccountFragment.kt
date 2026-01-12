package ru.zatsoft.b1000kurses.activity

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import ru.zatsoft.b1000kurses.R
import ru.zatsoft.b1000kurses.databinding.FragmentAccountBinding
import ru.zatsoft.b1000kurses.viewmodel.CourseViewModel
import kotlin.getValue


class AccountFragment : Fragment() {

    lateinit var binding: FragmentAccountBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentAccountBinding.inflate(
            inflater,
            container,
            false
        )

        binding.btnHome.setOnClickListener {
            findNavController().navigate(R.id.action_accountFragment_to_mainFragment)
        }

        binding.btnBookmark .setOnClickListener {
            findNavController().navigate(R.id.action_accountFragment_to_favoriteFragment)
        }

        return binding.root
    }
}