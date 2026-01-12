package ru.zatsoft.b1000kurses.activity

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import ru.zatsoft.b1000kurses.R
import ru.zatsoft.b1000kurses.adapter.CoursesAdapter
import ru.zatsoft.b1000kurses.adapter.OnInteractionListener
import ru.zatsoft.b1000kurses.databinding.FragmentFavoriteBinding
import ru.zatsoft.b1000kurses.dto.Course
import ru.zatsoft.b1000kurses.viewmodel.CourseViewModel
import kotlin.getValue

class FavoriteFragment : Fragment() {

    private val viewModel: CourseViewModel by viewModels(
        ownerProducer = ::requireParentFragment
    )

    lateinit var binding: FragmentFavoriteBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        println("MainFragment onCreateView")
        binding = FragmentFavoriteBinding.inflate(
            inflater,
            container,
            false
        )

        val courses = viewModel.favorites()
        courses.forEach { println("course ${it.title}") }

        val adapter = CoursesAdapter(object : OnInteractionListener {
            override fun onLike(course: Course) {}
        })

        with(binding) {
            adapter.also { recyclerView.adapter = it }

            adapter.submitList(courses)
            println("${courses.size}")

            btnHome.setOnClickListener {
                findNavController().navigate(R.id.action_favoriteFragment_to_mainFragment)
            }

            btnAccount.setOnClickListener {
                findNavController().navigate(R.id.action_favoriteFragment_to_accountFragment)
            }
        }
        return binding.root
    }
}