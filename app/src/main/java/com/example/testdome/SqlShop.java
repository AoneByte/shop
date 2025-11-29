package com.example.testdome;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class SqlShop extends SQLiteOpenHelper {

    public static final SqlShop m_initstanceshop = null;

    public static final String db = "shop.db";

    public static final int version = 1;

    public SqlShop(Context context) {
        super(context, db, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE shop(id integer primary key autoincrement, shopname TEXT,shopimage TEXT,shopage INTEGER)";
        db.execSQL(sql);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public static SqlShop getInstance(Context context){
        if (m_initstanceshop == null){
            return new SqlShop(context);
        }
        return m_initstanceshop;
    }
}
