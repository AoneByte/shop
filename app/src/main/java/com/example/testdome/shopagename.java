package com.example.testdome;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class shopagename extends SQLiteOpenHelper {

    private static final String name = "shopagename.db";
    private static final int version = 1;

    public shopagename(Context context) {
        super(context, name, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE shopagename (id integer primary key autoincrement,user integer,name TEXT, jiage integer,image TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
