package com.example.groupassignment;

import android.graphics.Paint;
import android.os.Bundle;
import android.widget.NumberPicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.graphics.Color;
import android.widget.NumberPicker;
import android.widget.TextView;

import java.lang.reflect.Field;

public class SignupAge extends AppCompatActivity {

    TextView textView;
    NumberPicker numberPicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup_age);

        // Adjust system window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.textView3);

        // Initialize and configure the NumberPicker
        NumberPicker numberPicker = findViewById(R.id.numberPicker);
        numberPicker.setMinValue(18);  // Minimum age
        numberPicker.setMaxValue(100); // Maximum age
        numberPicker.setValue(32);     // Default value
        numberPicker.setWrapSelectorWheel(true);
        textView.setText(String.format("Your age is %s", numberPicker.getValue()));


        numberPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                textView.setText(String.format("Your age is %s", newVal));
            }
        });
    }

}
