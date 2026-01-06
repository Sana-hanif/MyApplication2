package com.myfirstapplication.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Database Info
    public static final String DATABASE_NAME = "MoodDB.db";
    public static final int DATABASE_VERSION = 1;

    // Table Info
    public static final String TABLE_NAME = "moods";
    public static final String COL_ID = "id";
    public static final String COL_MOOD = "mood";
    public static final String COL_NOTE = "note";
    public static final String COL_DATE = "date";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MOOD + " TEXT, " +
                COL_NOTE + " TEXT, " +
                COL_DATE + " TEXT)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // INSERT MOOD
    public boolean insertMood(String mood, String note, String date) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_MOOD, mood);
        values.put(COL_NOTE, note);
        values.put(COL_DATE, date);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }

    // READ ALL MOODS
    public Cursor getAllMoods() {

        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_NAME + " ORDER BY " + COL_ID + " DESC",
                null
        );
    }
}
