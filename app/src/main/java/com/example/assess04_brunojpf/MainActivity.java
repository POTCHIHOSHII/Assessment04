package com.example.assess04_brunojpf;


import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etBirthdate;
    Spinner spGender;
    Button btnNext;
    int birthYear, birthMonth, birthDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etBirthdate = findViewById(R.id.etBirthdate);
        spGender = findViewById(R.id.spGender);
        btnNext = findViewById(R.id.btnNext);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.gender_array,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spGender.setAdapter(adapter);



        etBirthdate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            @SuppressLint("SetTextI18n") DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                    (DatePicker view, int selectedYear, int selectedMonth, int selectedDay) -> {
                        etBirthdate.setText((selectedMonth + 1) + "/" + selectedDay + "/" + selectedYear);
                        birthYear = selectedYear;
                        birthMonth = selectedMonth;
                        birthDay = selectedDay;
                    }, year, month, day);
            datePickerDialog.show();
        });

        btnNext.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String gender = spGender.getSelectedItem().toString();

            Intent intent = new Intent(MainActivity.this, SecondAct.class);
            intent.putExtra("name", name);
            intent.putExtra("gender", gender);
            intent.putExtra("year", birthYear);
            intent.putExtra("month", birthMonth);
            intent.putExtra("day", birthDay);
            startActivity(intent);
        });
    }
}
