package com.example.practice_52;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "books.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE books (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, author TEXT, year TEXT, genre TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void insertData(String name, String author, String year, String genre) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("author", author);
        cv.put("year", year);
        cv.put("genre", genre);
        db.insert("books", null, cv);
    }

    public String getData() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM books", null);
        StringBuilder sb = new StringBuilder();

        while (cursor.moveToNext()) {
            sb.append(cursor.getInt(0)).append(" ")
                    .append(cursor.getString(1)).append(" ")
                    .append(cursor.getString(2)).append(" ")
                    .append(cursor.getString(3)).append(" ")
                    .append(cursor.getString(4)).append("\n");
        }
        return sb.toString();
    }

    public void updateData(String id, String name, String author, String year, String genre) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("author", author);
        cv.put("year", year);
        cv.put("genre", genre);
        db.update("books", cv, "id=?", new String[]{id});
    }

    public void deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("books", "id=?", new String[]{id});
    }
}