package com.larebhasan.sayotasks

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.larebhasan.sayotasks.databinding.ActivityMainBinding
import com.larebhasan.sayotasks.databinding.BottomSheetAddTaskBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: TaskViewModel
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

     //  replace : viewModel = ViewModelProvider(this).get(TaskViewModel::class.java)
     //  with:
        val database = TaskDatabase.getDatabase(applicationContext)
        val taskDao = database.taskDao()
        val factory = TaskViewModelFactory(taskDao)
        viewModel = ViewModelProvider(this, factory)[TaskViewModel::class.java]


        // TaskAdapter
        binding.recyclerViewTasks.layoutManager = LinearLayoutManager(this)
        taskAdapter = TaskAdapter(emptyList())
        binding.recyclerViewTasks.adapter = taskAdapter

        // LiveData observer
        viewModel.taskList.observe(this) { newList ->
            taskAdapter.submitList(newList)
        }


        // FAB settings
        binding.fab.setOnClickListener {
            val bottomSheetBinding = BottomSheetAddTaskBinding.inflate(layoutInflater)
            val dialog = BottomSheetDialog(this)
            dialog.setContentView(bottomSheetBinding.root)
            dialog.show()

            // star logic
            var isStarred = false
            bottomSheetBinding.buttonAddToFavs.setOnClickListener {
                isStarred = !isStarred
                if (!isStarred) { bottomSheetBinding.buttonAddToFavs.setImageResource(R.drawable.ic_star_outline)}
                else{ bottomSheetBinding.buttonAddToFavs.setImageResource(R.drawable.ic_star_filled)}
            }

            // Save logic
            bottomSheetBinding.buttonSave.setOnClickListener {

                // Send input data (title and desc)
                val title = bottomSheetBinding.editTextAddTask.editText?.text.toString()
                val description = bottomSheetBinding.editTextAddDetails.editText?.text.toString()
                // Create a new Task
                val task = Task(title = title, description = description, isStarred = isStarred)
                viewModel.addTasks(task)
                dialog.dismiss()
            }
        }
        // Swipe to delete task
        val itemTouchHelperCallback =
            object : ItemTouchHelper.SimpleCallback(
                0,
                ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
            ) {

                override fun onMove(
                    recyclerView: RecyclerView,
                    viewHolder: RecyclerView.ViewHolder,
                    target: RecyclerView.ViewHolder
                ): Boolean {
                    return false
                }

                override fun onSwiped(
                    viewHolder: RecyclerView.ViewHolder,
                    direction: Int
                ) {
                    val position = viewHolder.bindingAdapterPosition
                    if (position == RecyclerView.NO_POSITION) return
                    val taskObject = taskAdapter.retrieveTask(position)
                    viewModel.deleteTask(taskObject)

                }
            }
        // Attach it to recyclerView with callback
        ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(binding.recyclerViewTasks)














    }










}