package ru.zatsoft.b1000kurses.activity

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import ru.zatsoft.b1000kurses.databinding.FragmentCourseBinding
import ru.zatsoft.b1000kurses.dto.Course

class CourseFragment : Fragment() {

    lateinit var binding: FragmentCourseBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {binding = FragmentCourseBinding.inflate(
                    inflater,
            container,
            false
        )
        val course = arguments?.getParcelable<Course>("course")
        if (course != null) {
            binding.tvTitle.text = course.title
            binding.tvContent.text = course.text
        }

        binding.btnReturn.setOnClickListener {
            findNavController(this).navigateUp()
        }
        return binding.root
    }
}