package com.myfirstapplication.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        CardView cardMood1 = findViewById(R.id.cardMood1);
        CardView cardMood2 = findViewById(R.id.cardMood2);
        CardView cardHistory1 = findViewById(R.id.cardHistory1);
        CardView cardHistory2 = findViewById(R.id.cardHistory2);

        cardMood1.setOnClickListener(v ->
                startActivity(new Intent(this, AddMoodActivity.class)));

        cardMood2.setOnClickListener(v ->
                startActivity(new Intent(this, AddMoodActivity.class)));

        cardHistory1.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        cardHistory2.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_home) {
            return true;

        } else if (id == R.id.menu_mood) {
            startActivity(new Intent(this, AddMoodActivity.class));
            return true;

        } else if (id == R.id.menu_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;

        } else if (id == R.id.menu_logout) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
