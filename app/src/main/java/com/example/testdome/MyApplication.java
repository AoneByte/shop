package com.example.testdome;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.testdome.data.User;

import java.util.List;
import java.util.Map;

public class MyApplication extends Application {
    public SQLiteDatabase db;   //db
    public MySqlete mySqlete;   //创建数据库实例

    public SqlShop MysqlShop;   //创建数据库实例

    public SQLiteDatabase shopdb;   //db

    public SQLiteDatabase shopnamedb;

    public static String uid;


    public SharedPreferences sj;
    @Override
    public void onCreate() {
        super.onCreate();

        mySqlete = new MySqlete(this);
        db = mySqlete.getWritableDatabase();

        Log.d("MyApplication","创建数据库成功了");

        sj = getSharedPreferences("user",MODE_PRIVATE);


        SqlShop shop = new SqlShop(this);
        shopdb = shop.getWritableDatabase();


        shopagename shopname = new shopagename(this);
        shopnamedb = shopname.getWritableDatabase();



//
//        for (int i = 0; i < 10; i++){
//           shopdb.execSQL("insert into shop(shopname,shopimage,shopage) values ('苹果手机','mipmap-hdpi/vivo.jpg',2999);");
//       }

    }

    public SQLiteDatabase getSqldb(){
        return this.db;
    }
    public MySqlete getSql(){
        return this.mySqlete;
    }

}
