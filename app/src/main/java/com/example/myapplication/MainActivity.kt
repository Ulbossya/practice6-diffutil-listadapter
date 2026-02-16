package com.example.myapplication
 import android.app.AlertDialog
 import android.os.Bundle
    import android.widget.Button
 import android.widget.EditText
 import androidx.activity.ComponentActivity
    import androidx.activity.viewModels
    import androidx.recyclerview.widget.LinearLayoutManager
    import androidx.recyclerview.widget.RecyclerView
 import com.example.myapplication.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        val adapter = TaskAdapter(
            onEdit = { position -> showEditDialog(position) },
            onDelete = { position -> viewModel.removeTask(position) }
        )


        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.tasks.observe(this) {
            adapter.submitList(it)
        }

        btnAdd.setOnClickListener {
            viewModel.addTask()
        }

    }
    private fun showEditDialog(position: Int) {
        val task = viewModel.tasks.value?.get(position) ?: return

        val editText = EditText(this).apply {
            setText(task.title)
        }

        AlertDialog.Builder(this)
            .setTitle("Изменить задачу")
            .setView(editText)
            .setPositiveButton("Done") { _, _ ->
                val newTitle = editText.text.toString()
                viewModel.updateTask(position, newTitle)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

}
