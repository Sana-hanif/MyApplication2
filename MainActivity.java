package com.myfirstapplication.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAddMood = findViewById(R.id.btnAddMood);

        btnAddMood.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, com.myfirstapplication.myapplication .AddMoodActivity.class))
        );
    }
}
