package edu.uol.studentcounter;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class StudentsActivity extends Activity {
    private StudentStore store;
    private ArrayAdapter<String> adapter;
    private TextView status;
    private Button refreshButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students);

        status = findViewById(R.id.listStatus);
        refreshButton = findViewById(R.id.refreshButton);
        ListView list = findViewById(R.id.studentList);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        list.setAdapter(adapter);
        store = new StudentStore();

        findViewById(R.id.backButton).setOnClickListener(view -> finish());
        refreshButton.setOnClickListener(view -> loadStudents());
        loadStudents();
    }

    private void loadStudents() {
        refreshButton.setEnabled(false);
        status.setText(R.string.loading);
        adapter.clear();

        store.load().addOnCompleteListener(task -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            refreshButton.setEnabled(true);
            if (!task.isSuccessful()) {
                status.setText(R.string.read_failed);
                return;
            }

            List<String> students = new ArrayList<>();
            for (QueryDocumentSnapshot document : task.getResult()) {
                students.add(getString(R.string.student_row, document.getId(),
                        document.getString("name"), document.getString("section")));
            }
            adapter.addAll(students);
            status.setText(students.isEmpty() ? getString(R.string.no_students)
                    : getResources().getQuantityString(R.plurals.record_count,
                            students.size(), students.size()));
        });
    }
}
