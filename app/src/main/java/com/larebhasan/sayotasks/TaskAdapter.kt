package com.larebhasan.sayotasks
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.larebhasan.sayotasks.databinding.ItemTaskBinding

class TaskAdapter(private var tasks: List<Task>)
    : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>(){

    fun submitList (newList: List<Task>)  {
        tasks = newList
        notifyDataSetChanged()
    }

    fun retrieveTask(position: Int): Task{
        return tasks[position]
    }

    override fun getItemCount() = tasks.size

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemTaskBinding.inflate(inflater, parent,false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        val task = tasks[position]
        holder.binding.apply {
            textViewTitle.text = task.title
            textViewDescription.text = task.description
            checkboxIsDone.isChecked = task.isDone
            if(!task.isStarred){ imageViewIsStarred.setImageResource(R.drawable.ic_star_outline)}
            else {imageViewIsStarred.setImageResource(R.drawable.ic_star_filled)}

            imageViewIsStarred.setOnClickListener {

//                task.isStarred = !task.isStarred
                if(!task.isStarred){ imageViewIsStarred.setImageResource(R.drawable.ic_star_outline)}
                else {imageViewIsStarred.setImageResource(R.drawable.ic_star_filled)}
            }
            
        }

    }

    class TaskViewHolder(val binding: ItemTaskBinding)
    : RecyclerView.ViewHolder(binding.root)

}