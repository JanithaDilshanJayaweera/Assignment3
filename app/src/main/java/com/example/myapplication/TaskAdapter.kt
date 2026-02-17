package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.Task
import com.example.myapplication.databinding.ItemTaskBinding

// We added two functions to the constructor to handle clicks!
class TaskAdapter(
    private val onTaskChecked: (Task, Boolean) -> Unit,
    private val onTaskLongClick: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TasksComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val currentTask = getItem(position)
        holder.bind(currentTask, onTaskChecked, onTaskLongClick)
    }

    class TaskViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(
            task: Task,
            onTaskChecked: (Task, Boolean) -> Unit,
            onTaskLongClick: (Task) -> Unit
        ) {
            binding.textViewTitle.text = task.title
            binding.textViewDescription.text = task.description

            // 1. Unhook the listener briefly so it doesn't fire accidentally while scrolling
            binding.checkBoxCompleted.setOnCheckedChangeListener(null)
            binding.checkBoxCompleted.isChecked = task.isCompleted

            // 2. Listen for the user checking the box to mark as completed
            binding.checkBoxCompleted.setOnCheckedChangeListener { _, isChecked ->
                onTaskChecked(task, isChecked)
            }

            // 3. Listen for a "long press" to delete the task
            binding.root.setOnLongClickListener {
                onTaskLongClick(task)
                true // Tells Android we handled the long click
            }
        }
    }

    class TasksComparator : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem == newItem
    }
}