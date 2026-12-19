package edu.uol.studentcounter;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText nameInput;
    private EditText sectionInput;
    private Button saveButton;
    private TextView status;
    private StudentStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        sectionInput = findViewById(R.id.sectionInput);
        saveButton = findViewById(R.id.saveButton);
        status = findViewById(R.id.saveStatus);
        store = new StudentStore();

        saveButton.setOnClickListener(view -> saveStudent());
        findViewById(R.id.viewStudentsButton).setOnClickListener(view ->
                startActivity(new Intent(this, StudentsActivity.class)));
    }

    private void saveStudent() {
        String name = nameInput.getText().toString().trim();
        String section = sectionInput.getText().toString().trim();
        nameInput.setError(null);
        sectionInput.setError(null);

        if (name.isEmpty()) {
            nameInput.setError(getString(R.string.enter_name));
        }
        if (section.isEmpty()) {
            sectionInput.setError(getString(R.string.enter_section));
        }
        if (name.isEmpty() || section.isEmpty()) {
            status.setText(R.string.complete_fields);
            return;
        }

        setSaving(true);
        status.setText(R.string.saving);
        store.save(name, section).addOnCompleteListener(task -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            setSaving(false);
            if (task.isSuccessful()) {
                nameInput.getText().clear();
                sectionInput.getText().clear();
                status.setText(getString(R.string.saved_student, task.getResult()));
            } else {
                status.setText(R.string.save_failed);
            }
        });
    }

    private void setSaving(boolean saving) {
        nameInput.setEnabled(!saving);
        sectionInput.setEnabled(!saving);
        saveButton.setEnabled(!saving);
    }
}
