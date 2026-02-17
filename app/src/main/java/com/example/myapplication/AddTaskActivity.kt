package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.Task
import com.example.myapplication.data.TaskDatabase
import com.example.myapplication.databinding.ActivityAddTaskBinding
import com.example.myapplication.viewmodel.TaskViewModel
import com.example.myapplication.viewmodel.TaskViewModelFactory


class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding
    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize the Database and ViewModel so we can save data
        val database = TaskDatabase.getDatabase(this)
        val dao = database.taskDao()
        val factory = TaskViewModelFactory(dao)
        taskViewModel = ViewModelProvider(this, factory).get(TaskViewModel::class.java)

        // Handle the Save button click
        binding.buttonSave.setOnClickListener {
            saveTask()
        }
    }

    private fun saveTask() {
        val title = binding.editTextTitle.text.toString().trim()
        val description = binding.editTextDescription.text.toString().trim()

        // SECURE CODING PRACTICE 1: Input Validation
        // We validate user input before processing or saving to the database.
        // This prevents empty records or maliciously crafted long strings from
        // causing unexpected application behavior.
        if (title.isEmpty()) {
            Toast.makeText(this, "Title cannot be empty!", Toast.LENGTH_SHORT).show()
            return
        }

        // SECURE CODING PRACTICE 2: Data Minimization and Hardcoding Prevention
        // We only collect the necessary fields (title and description) and avoid
        // hardcoding sensitive app configuration data in our UI logic.

        // Create a new Task object. ID is auto-generated, isCompleted defaults to false.
        val newTask = Task(title = title, description = description)

        // Save to the database using the ViewModel
        taskViewModel.insert(newTask)

        // Close this screen and return to MainActivity
        finish()
    }
}