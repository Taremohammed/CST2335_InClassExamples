package com.example.inclassexamples_w20;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Change layout here: linear, grid, or constraint
        setContentView(R.layout.activity_main_constraint);

        // Find views
        TextView label = findViewById(R.id.label);
        EditText editText = findViewById(R.id.editText1);
        Button button = findViewById(R.id.button_press);
        CheckBox checkBox = findViewById(R.id.checkbox1);

        // Button click listener
        button.setOnClickListener(v -> {
            // Get text from EditText
            String input = editText.getText().toString();

            // Update TextView
            label.setText(input);

            // Show Toast
            Toast.makeText(MainActivity.this,
                    getResources().getString(R.string.toast_message),
                    Toast.LENGTH_SHORT).show();
        });

        // Checkbox change listener
        checkBox.setOnCheckedChangeListener((cb, isChecked) -> {
            // Determine state: "on" or "off"
            String state = getResources().getString(isChecked ? R.string.on : R.string.off);

            // Create message for Snackbar
            String message = getResources().getString(R.string.checkbox_message, state);

            // Show Snackbar with Undo action
            Snackbar.make(editText, message, Snackbar.LENGTH_LONG)
                    .setAction("Undo", click -> cb.setChecked(!isChecked))
                    .show();
        });
    }
}
