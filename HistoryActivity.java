package com.myfirstapplication.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ListView listView = findViewById(R.id.listView);
        DBHelper db = new DBHelper(this);

        Cursor cursor = db.getAllMoods();
        ArrayList<String> data = new ArrayList<>();

        while (cursor.moveToNext()) {
            String mood = cursor.getString(1);
            String note = cursor.getString(2);
            String date = cursor.getString(3);
            data.add(mood + "\n" + note + "\n" + date);
        }

        listView.setAdapter(
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, data));
    }
}
