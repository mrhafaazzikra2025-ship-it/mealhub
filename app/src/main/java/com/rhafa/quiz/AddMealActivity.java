package com.rhafa.quiz;

import android.os.Bundle;

import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class AddMealActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meal);

        EditText name = findViewById(R.id.etName);
        EditText desc = findViewById(R.id.etDesc);
        EditText date = findViewById(R.id.etDate);

        MealViewModel viewModel = new ViewModelProvider(this).get(MealViewModel.class);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            Meal meal = new Meal();
            meal.name = name.getText().toString();
            meal.description = desc.getText().toString();
            meal.date = date.getText().toString();

            viewModel.insert(meal);

            finish(); // go back
        });
    }
}