package com.example.a1690489968;


import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.a1690489968.R;
import com.example.a1690489968.StudentDBHelper;

public class MainActivity extends AppCompatActivity {
    private EditText FullName, StudentId, Email;
    private Spinner spinnerDepartment;
    private RadioGroup radioGroupGender;
    private Button btnRegister, btnViewAll;
    private StudentDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        FullName = findViewById(R.id.FullName);
        StudentId = findViewById(R.id.StudentId);
        Email = findViewById(R.id.Email);
        spinnerDepartment = findViewById(R.id.spinnerDepartment);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        btnRegister = findViewById(R.id.btnRegister);
        btnViewAll = findViewById(R.id.btnViewAll);

        // Initialize database
        dbHelper = new StudentDBHelper(this);

        // Set up department spinner
        String[] departments = {"Computer Science", "Engineering", "Business", "Arts"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, departments);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDepartment.setAdapter(adapter);

        // Register button click
        btnRegister.setOnClickListener(v -> registerStudent());

        // View All button click (Bonus)
        btnViewAll.setOnClickListener(v -> viewAllStudents());
    }

    private void registerStudent() {
        String name = FullName.getText().toString().trim();
        String studentId = StudentId.getText().toString().trim();
        String department = spinnerDepartment.getSelectedItem().toString();
        String email = Email.getText().toString().trim();

        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedGender = findViewById(selectedGenderId);
        String gender = selectedGender.getText().toString();

        // Input validation
        if (name.isEmpty() || studentId.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert into database
        boolean isInserted = dbHelper.insertStudent(name, studentId, department, email, gender);
        if (isInserted) {
            Toast.makeText(this, "Student Registered Successfully", Toast.LENGTH_SHORT).show();
            clearForm();
        } else {
            Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void viewAllStudents() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + StudentDBHelper.TABLE_NAME, null);

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No records found", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder data = new StringBuilder();
        while (cursor.moveToNext()) {
            data.append("ID: ").append(cursor.getString(0)).append("\n");
            data.append("Name: ").append(cursor.getString(1)).append("\n");
            data.append("Student ID: ").append(cursor.getString(2)).append("\n");
            data.append("Department: ").append(cursor.getString(3)).append("\n");
            data.append("Email: ").append(cursor.getString(4)).append("\n");
            data.append("Gender: ").append(cursor.getString(5)).append("\n\n");
        }

        new AlertDialog.Builder(this)
                .setTitle("All Students")
                .setMessage(data.toString())
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();

        cursor.close();
    }

    private void clearForm() {
        FullName.setText("");
        StudentId.setText("");
        Email.setText("");
        spinnerDepartment.setSelection(0);
        radioGroupGender.clearCheck();
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}