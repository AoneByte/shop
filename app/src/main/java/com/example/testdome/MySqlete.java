package com.example.testdome;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.ContentView;
import androidx.annotation.Nullable;
import com.example.testdome.data.User;

import java.util.List;

public class MySqlete extends SQLiteOpenHelper {

    private static final String DB_NAME = "user.db";
    private static final int DB_VERSION = 1;

    private SQLiteDatabase db;
    public MySqlete(Context context) {
        super(context, "DB_NAME", null, DB_VERSION);
    }

    private static MySqlete m_initstance;



    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users(id integer primary key autoincrement,name TEXT,pass TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public static MySqlete Getinitstance(Context context) {

        if (m_initstance == null){
            return new MySqlete(context);
        }
        return m_initstance;
    }


    public int instert(User user) {

        ContentValues values = new ContentValues();


        values.put("id", user.id);
        values.put("user", user.user);
        values.put("pass", user.pass);

        db.insert("users",null,values);

        return 0;
    }
}
