package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.data.TaskDatabase
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.viewmodel.TaskViewModel
import com.example.myapplication.viewmodel.TaskViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setting up the database and viewmodel
        val database = TaskDatabase.getDatabase(this)
        val dao = database.taskDao()
        val factory = TaskViewModelFactory(dao)

        taskViewModel = ViewModelProvider(this, factory).get(TaskViewModel::class.java)

        // Using an explicit intent here is a good security practice. 
        // It ensures we only open the exact activity we want within our app, 
        // preventing other malicious apps from intercepting the request.
        val adapter = TaskAdapter(
            onTaskChecked = { task, isChecked ->
                val updatedTask = task.copy(isCompleted = isChecked)
                taskViewModel.update(updatedTask)
            },
            onTaskLongClick = { task ->
                taskViewModel.delete(task)
            }
        )
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        taskViewModel.allTasks.observe(this) { tasks ->
            tasks?.let { adapter.submitList(it) }
        }

        binding.fabAddTask.setOnClickListener {
            // Explicitly defining the target class to avoid intent hijacking
            val intent = Intent(this@MainActivity, AddTaskActivity::class.java)
            startActivity(intent)
        }
    }
}
