package com.example.firstpractical;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText text1 = findViewById(R.id.text1);
        EditText text2 = findViewById(R.id.text2);
        Button button_check = findViewById(R.id.button_check);
        Button button_print = findViewById(R.id.button_print);
        TextView view = findViewById(R.id.output);

        button_print.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = text1.getText().toString();
                view.setText(input);
            }
        });

        button_check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input1 = text1.getText().toString();
                String input2 = text2.getText().toString();
                if (input1.equals(input2))
                {
                    view.setText("Same");
                }
                else
                {
                    view.setText("Not same");
                }
            }
        });
    }
}