package com.example.offlinepostsapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "offline_posts.db";
    private static final int DATABASE_VERSION = 1;

    // Table name
    public static final String TABLE_POSTS = "posts";

    // Columns
    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    public static final String COL_BODY = "body";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // CREATE TABLE
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE =
                "CREATE TABLE " + TABLE_POSTS + " (" +
                        COL_ID + " INTEGER PRIMARY KEY, " +
                        COL_TITLE + " TEXT, " +
                        COL_BODY + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    // DROP & RECREATE TABLE
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_POSTS);
        onCreate(db);
    }

    // =======================
    // INSERT DATA (CREATE)
    // =======================
    public void insertPost(int id, String title, String body) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_ID, id);
        values.put(COL_TITLE, title);
        values.put(COL_BODY, body);

        db.insert(TABLE_POSTS, null, values);
        db.close();
    }

    // =======================
    // READ DATA
    // =======================
    public List<String> getAllPosts() {
        List<String> postsList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_POSTS, null);

        if (cursor.moveToFirst()) {
            do {
                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_TITLE));
                String body = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_BODY));

                postsList.add(title + "\n" + body);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return postsList;
    }

    // =======================
    // DELETE ALL (OPTIONAL)
    // =======================
    public void deleteAllPosts() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_POSTS, null, null);
        db.close();
    }
}
