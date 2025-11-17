package com.example.s71682_lab3_task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Existing method: Handles the "Say Hello" button click
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name",
                    Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // New method: Handles the "Clear" button click
    public void clearText(View view) {
        // i. Clear edtName
        edtName.setText("");
        // ii. Clear txtResult
        txtResult.setText("");

        // iii. Show a Toast message "Cleared" for a long duration (closest to 2 seconds)
        Toast.makeText(this, "Cleared", Toast.LENGTH_LONG).show();
    }
}