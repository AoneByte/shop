package com.example.testdome;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.testdome.data.Shop;
import com.example.testdome.data.Usershop;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class shopActivity extends AppCompatActivity implements View.OnClickListener {

    private GridLayout gridLayout;
    private Button btn;

    private ViewGroup p;

    private LayoutInflater inflater;


    private View shopone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shop);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.back).setOnClickListener(this);
        findViewById(R.id.shop_car).setOnClickListener(this);
        gridLayout =  findViewById(R.id.gl_channel);
        p  = findViewById(R.id.main);
        inflater = LayoutInflater.from(this);


        gridLayout.setColumnCount(2);
        List<Shop> ss = new ArrayList<Shop>();
        MyApplication myshop = (MyApplication)getApplication();
        SQLiteDatabase db = myshop.shopdb;

        Cursor cursor = db.rawQuery("select * from shop",null);
        if (cursor.moveToFirst()) {

            for (int i = 0; i < cursor.getCount(); i++) {
                Shop shops = new Shop();
                shops.id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                shops.name = cursor.getString(cursor.getColumnIndexOrThrow("shopname"));
                shops.shopage = cursor.getInt(cursor.getColumnIndexOrThrow("shopage"));
                shops.image = cursor.getString(cursor.getColumnIndexOrThrow("shopimage"));
                ss.add(shops);
                Log.d("shopActivity","id:" + shops.id + "name:" + shops.name + "shopage:" + shops.shopage);
                cursor.moveToNext();
            }

            Log.d("shopActivity","ss--- "+ ss.get(1).id);
            Log.d("shopActivity","ss--- "+ ss.get(2).id);

            for (int y = 0; y < ss.size(); y++) {


                //绑定视图
                shopone = inflater.inflate(R.layout.commodiy, p, false);

                //设置标题
                TextView tv = shopone.findViewById(R.id.name);
                Log.d("shopActivity","ss "+ ss.get(y).id);
                tv.setText(ss.get(y).name);

                //设置图片
                ImageView im = shopone.findViewById(R.id.image_btn);
                String imagepath = String.format("%s",ss.get(y).image);
                int rid = getResources().getIdentifier(ss.get(y).image,"drawable",getPackageName());
                im.setBackgroundResource(rid);

                //设置价格
                TextView tv_age = shopone.findViewById(R.id.age_shop);
                tv_age.setText(String.format("%s",ss.get(y).shopage));


                //设置监听
                //获取当前位置
                int shangping = y;
                shopone.findViewById(R.id.shop_car_btn).setOnClickListener(v -> {
                    MyApplication my = (MyApplication)getApplication();

                    ContentValues cdata = new ContentValues();
                    cdata.put("user",MyApplication.uid);
                    cdata.put("name",ss.get(shangping).name);
                    cdata.put("jiage",ss.get(shangping).shopage);
                    cdata.put("image",ss.get(shangping).image);
                    long insetdb = my.shopnamedb.insert("shopagename",null,cdata);

                    Toast.makeText(this,"加入购物车",Toast.LENGTH_SHORT).show();



                });



                gridLayout.addView(shopone);

            }
            cursor.close();
        }



    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.back){
            Log.d("shopActivity","back被点击了");
            finish();
        }
        if (v.getId() == R.id.shop_car){
            Intent intent = new Intent(this, shopcarActivity.class);
            startActivity(intent);
            Toast.makeText(this,"跳转购物车",Toast.LENGTH_LONG).show();
        }
    }
    private void SetNameShopAge(Usershop up){
//        MyApplication myApplication = (MyApplication)getApplication();
//        myApplication.shopnamedb.rawQuery("insert into shopagename(id,age,name,jiage) values(?,?,?,?)",up.user.id,up.
//
//                );
    }


}