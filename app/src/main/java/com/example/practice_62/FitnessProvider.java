package com.example.practice_62;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;

import java.util.ArrayList;

public class FitnessProvider extends ContentProvider {

    static final String AUTHORITY = "com.example.practice_62.provider";
    static final String PATH = "users";
    static final int USERS = 1;

    static UriMatcher uriMatcher = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        uriMatcher.addURI(AUTHORITY, PATH, USERS);
    }

    static ArrayList<String[]> data = new ArrayList<>();

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {

        if (uriMatcher.match(uri) != USERS) {
            throw new IllegalArgumentException("Wrong URI");
        }

        String[] row = new String[]{
                values.getAsString("name"),
                values.getAsString("age"),
                values.getAsString("weight"),
                values.getAsString("goal"),
                values.getAsString("experience")
        };

        data.add(row);

        return uri;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {

        if (uriMatcher.match(uri) != USERS) {
            throw new IllegalArgumentException("Wrong URI");
        }

        MatrixCursor cursor = new MatrixCursor(new String[]{
                "name","age","weight","goal","experience"
        });

        for (String[] row : data) {
            cursor.addRow(row);
        }

        return cursor;
    }

    @Override public int delete(Uri uri, String s, String[] strings) { return 0; }
    @Override public int update(Uri uri, ContentValues contentValues, String s, String[] strings) { return 0; }
    @Override public String getType(Uri uri) { return null; }
}