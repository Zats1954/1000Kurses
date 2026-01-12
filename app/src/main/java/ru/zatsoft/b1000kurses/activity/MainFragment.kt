package ru.zatsoft.b1000kurses.activity

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import ru.zatsoft.b1000kurses.R
import ru.zatsoft.b1000kurses.adapter.CoursesAdapter
import ru.zatsoft.b1000kurses.adapter.OnInteractionListener
import ru.zatsoft.b1000kurses.databinding.FragmentMainBinding
import ru.zatsoft.b1000kurses.dto.Course
import ru.zatsoft.b1000kurses.viewmodel.CourseViewModel
import kotlin.getValue

class MainFragment : Fragment() {

    private val viewModel: CourseViewModel by viewModels(
        ownerProducer = ::requireParentFragment
    )

    lateinit var binding: FragmentMainBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        println("MainFragment onCreateView")
        binding = FragmentMainBinding.inflate(
            inflater,
            container,
            false
        )

        val courses = viewModel.courses
        courses.value?.forEach { println("course ${it.title}") }

        val adapter = CoursesAdapter(object : OnInteractionListener {
            override fun onLike(course: Course) {
                viewModel.likeById(course.id)
            }
            override fun onDetails(course: Course) {
                findNavController().navigate(R.id.action_mainFragment_to_courseFragment, bundleOf("course" to course))
            }
        }
        )

        binding.recyclerView.adapter = adapter

        viewModel.courses.observe(viewLifecycleOwner, {
            adapter.submitList(it)
            println("$it.toString()")
        })

        binding.btnBookmark.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_favoriteFragment)
        }

        binding.btnAccount.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_accountFragment)
        }

        binding.btnSort.setOnClickListener {
            viewModel.sortCourses()
         }
        return binding.root
    }
}
