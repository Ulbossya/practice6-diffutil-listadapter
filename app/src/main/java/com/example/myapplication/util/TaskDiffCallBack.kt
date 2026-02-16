package com.example.myapplication.util

import androidx.recyclerview.widget.DiffUtil
import com.example.myapplication.model.Task

class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {

    // Бұл сол элемент пе? (ID арқылы)
    override fun areItemsTheSame(
        oldItem: Task,
        newItem: Task
    ): Boolean {
        return oldItem.id == newItem.id
    }

    // Контент өзгерді ме?
    override fun areContentsTheSame(
        oldItem: Task,
        newItem: Task
    ): Boolean {
        return oldItem == newItem
    }
}
