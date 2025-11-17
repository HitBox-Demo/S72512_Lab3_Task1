package com.example.s72512_lab3_task1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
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

    // method linked to the the XML button
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // method clearText
    public void clearText(View view) {
        // i. Clear edtname
        edtName.setText("");
        // ii. Clear txtResult
        txtResult.setText("");
        // iii. Called Toast with message "Cleared"
        Toast.makeText(this, "Cleared", Toast.LENGTH_SHORT).show();
    }
}