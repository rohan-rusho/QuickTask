package com.wFiniksBrowser_12970912;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private final List<String> tasks;
    private final OnRemoveListener removeListener;

    public interface OnRemoveListener {
        void onRemove(int position);
    }

    public TaskAdapter(List<String> tasks, OnRemoveListener listener) {
        this.tasks = tasks;
        this.removeListener = listener;
    }

    @Override
    public TaskViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(v, removeListener);
    }

    @Override
    public void onBindViewHolder(TaskViewHolder holder, int position) {
        holder.textTask.setText(tasks.get(position));
        holder.btnDelete.setOnClickListener(v -> removeListener.onRemove(position));
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView textTask;
        ImageButton btnDelete;
        TaskViewHolder(View itemView, OnRemoveListener listener) {
            super(itemView);
            textTask = itemView.findViewById(R.id.textTask);
            btnDelete = itemView.findViewById(R.id.btnDeleteTask);
        }
    }
}