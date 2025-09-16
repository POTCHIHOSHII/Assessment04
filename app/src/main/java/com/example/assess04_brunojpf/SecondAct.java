package com.example.assess04_brunojpf;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class SecondAct extends AppCompatActivity {

    TextView tvGreeting, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String gender = intent.getStringExtra("gender");
        int year = intent.getIntExtra("year", 0);
        int month = intent.getIntExtra("month", 0);
        int day = intent.getIntExtra("day", 0);

        String prefix = gender.equalsIgnoreCase("Female") ? "Ms. " : "Mr. ";
        tvGreeting.setText("Hi " + prefix + name);

        int age = calculateAge(year, month, day);
        tvAge.setText("Your Age is: " + age);

        btnBack.setOnClickListener(v -> {
            Intent backIntent = new Intent(SecondAct.this, MainActivity.class);
            startActivity(backIntent);
            finish();
        });
    }

    private int calculateAge(int year, int month, int day) {
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - year;

        if (today.get(Calendar.MONTH) < month ||
                (today.get(Calendar.MONTH) == month && today.get(Calendar.DAY_OF_MONTH) < day)) {
            age--;
        }
        return age;
    }
}
