package com.wFiniksBrowser_12970912;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    private EditText inputTask;
    private Button btnAddTask, btnClearAll;
    private RecyclerView recyclerTasks;
    private TaskAdapter taskAdapter;
    private List<String> tasks;
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "quicktask_prefs";
    private static final String KEY_TASKS = "tasks";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTask = findViewById(R.id.inputTask);
        btnAddTask = findViewById(R.id.btnAddTask);
        btnClearAll = findViewById(R.id.btnClearAll);
        recyclerTasks = findViewById(R.id.recyclerTasks);

        prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        tasks = loadTasks();

        taskAdapter = new TaskAdapter(tasks, this::removeTask);
        recyclerTasks.setLayoutManager(new LinearLayoutManager(this));
        recyclerTasks.setAdapter(taskAdapter);

        btnAddTask.setOnClickListener(v -> {
            String task = inputTask.getText().toString().trim();
            if (TextUtils.isEmpty(task)) {
                inputTask.setError("Task name required");
                return;
            }
            tasks.add(task);
            saveTasks();
            taskAdapter.notifyItemInserted(tasks.size() - 1);
            inputTask.setText("");
        });

        btnClearAll.setOnClickListener(v -> {
            // Show confirmation dialog before clearing all
            new AlertDialog.Builder(this)
                    .setTitle("Clear All Tasks")
                    .setMessage("Are you sure you want to delete all tasks?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        tasks.clear();
                        saveTasks();
                        taskAdapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private List<String> loadTasks() {
        String saved = prefs.getString(KEY_TASKS, "");
        List<String> list = new ArrayList<>();
        if (!TextUtils.isEmpty(saved)) {
            String[] arr = saved.split("\\|");
            Collections.addAll(list, arr);
        }
        return list;
    }

    private void saveTasks() {
        StringBuilder sb = new StringBuilder();
        for (String t : tasks) {
            if (sb.length() > 0) sb.append("|");
            sb.append(t.replace("|", "⎮")); // avoid separator collision
        }
        prefs.edit().putString(KEY_TASKS, sb.toString()).apply();
    }

    private void removeTask(int position) {
        tasks.remove(position);
        saveTasks();
        taskAdapter.notifyItemRemoved(position);
    }
}