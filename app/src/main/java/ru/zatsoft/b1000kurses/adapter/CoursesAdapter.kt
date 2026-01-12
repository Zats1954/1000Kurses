package ru.zatsoft.b1000kurses.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.zatsoft.b1000kurses.databinding.CardCourseBinding
import ru.zatsoft.b1000kurses.dto.Course


interface OnInteractionListener {
    fun onLike(course: Course) {}
    fun onDetails(course: Course) {}
}

class CoursesAdapter(private val onInteractionListener: OnInteractionListener) :
    ListAdapter<Course, CourseViewHolder>(CourseDiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = CardCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding, onInteractionListener)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = getItem(position)
        holder.bind(course)
    }
}

class CourseViewHolder(
    private val binding: CardCourseBinding,
    private val onInteractionListener: OnInteractionListener,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(course: Course) {
        binding.apply {

            tvTitle.text = course.title
            tvContent.text = course.text
            tvRate.text = course.rate.toString()
            tvDate.text = course.startDate
            btnBookmark.isSelected = course.hasLike
            btnDetails.setOnClickListener { onInteractionListener.onDetails(course) }

//            btnBookmark.setOnClickListener { onInteractionListener.onLike(course) }

            tvPrice.text = "${course.price} Р"

            btnBookmark.setOnClickListener {
                onInteractionListener.onLike(course)
                btnBookmark.isSelected = !btnBookmark.isSelected
            }
        }
    }
}

class CourseDiffCallback : DiffUtil.ItemCallback<Course>() {
    override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
        return oldItem == newItem
    }
}
