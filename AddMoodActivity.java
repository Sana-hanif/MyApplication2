package com.myfirstapplication.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddMoodActivity extends AppCompatActivity {

    RadioGroup moodGroup;
    EditText etNote;
    Button btnSave;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_mood);

        moodGroup = findViewById(R.id.moodGroup);
        etNote = findViewById(R.id.etNote);
        btnSave = findViewById(R.id.btnSaveMood);

        dbHelper = new DBHelper(this);

        btnSave.setOnClickListener(v -> {

            int selectedId = moodGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select a mood", Toast.LENGTH_SHORT).show();
                return;
            }

            String mood = "";

            if (selectedId == R.id.rbHappy) mood = "Happy";
            else if (selectedId == R.id.rbNeutral) mood = "Neutral";
            else if (selectedId == R.id.rbSad) mood = "Sad";
            else if (selectedId == R.id.rbAngry) mood = "Angry";
            else if (selectedId == R.id.rbTired) mood = "Tired";

            String note = etNote.getText().toString();
            String date = String.valueOf(System.currentTimeMillis());

            boolean inserted = dbHelper.insertMood(mood, note, date);

            if (inserted) {
                Toast.makeText(this, "Mood Saved", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error saving mood", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
