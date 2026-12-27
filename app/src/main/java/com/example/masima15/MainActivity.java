package com.example.masima15;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText startNum;
    private EditText step;
        private TextView result;
        @Override
        public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        startNum = findViewById(R.id.StartNum);
        step = findViewById(R.id.Step);
        result = findViewById(R.id.resultText);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.cal) {
            startNum.setText("");
            step.setText("");
            result.setText("תוצאה:");
            return true;
        }

        String s1 = startNum.getText().toString().trim();
        String s2 = step.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            result.setText("שגיאה: יש להזין שני מספרים.");
            return true;
        }

        double num1, num2;
        try {
            num1 = Double.parseDouble(s1);
            num2 = Double.parseDouble(s2);
        } catch (NumberFormatException e) {
            result.setText("שגיאה: קלט לא תקין.");
            return true;
        }

        if (id == R.id.plus) {
            result.setText("תוצאה: " + (num1 + num2));
            return true;
        } else if (id == R.id.minus) {
            result.setText("תוצאה: " + (num1 - num2));
            return true;
        } else if (id == R.id.multipul) {
            result.setText("תוצאה: " + (num1 * num2));
            return true;
        } else if (id == R.id.divid) {
            if (num2 == 0) {
                result.setText("שגיאה.");
            } else {
                result.setText("תוצאה: " + (num1 / num2));
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}

