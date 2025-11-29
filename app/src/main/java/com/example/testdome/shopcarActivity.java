package com.example.testdome;

import android.content.ContentValues;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.testdome.data.Usershop;

import java.util.ArrayList;
import java.util.List;

public class shopcarActivity extends AppCompatActivity implements View.OnClickListener {



    private LayoutInflater lf;

    private int number = 0;

    private MyApplication myApplication;
    private Cursor cursor = null;

    private List<Usershop> sp;

    private  int y = 0;

    private TextView zj;

    private List<CheckBox> cblist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shopcar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cblist = new ArrayList<>();

        findViewById(R.id.back).setOnClickListener(this);
        TextView tv = findViewById(R.id.shop_car);
        Button bt = findViewById(R.id.clear);
        bt.setOnClickListener(this);
        tv.setVisibility(View.GONE);
        bt.setVisibility(View.VISIBLE);

        zj = findViewById(R.id.zj);
        zj.setText(String.format("%s",number));

        CheckBox qxcb = findViewById(R.id.qx);
        qxcb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                for (int x = 0 ;x <cblist.size() ; x++){

                    CheckBox cc = cblist.get(x).findViewById(R.id.cb);
                    if (isChecked){

                        cc.setChecked(true);
                    }
                    else {
                        cc.setChecked(false);
                    }
                }
            }
        });



        GridLayout gl = findViewById(R.id.gl_sp);
        lf = LayoutInflater.from(this);
        myApplication = (MyApplication)getApplication();

        sp = new ArrayList<>();
        int listsize = 0;
        cursor = myApplication.shopnamedb.query("shopagename",null,"user = ?",new String[]{MyApplication.uid},null,null,null);
        Log.d("shopcarActivity","cursor 执行成功" );
        Log.d("shopcarActivity","当前 uid " + MyApplication.uid );
        listsize = cursor.getCount();
        Log.d("shopcarActivity","当前返回行数：" + listsize);
        if (cursor.moveToFirst()){

            do{
                Usershop up = new Usershop();
                up.shop. name= cursor.getString(cursor.getColumnIndexOrThrow("name"));
                up.shop.image = cursor.getString(cursor.getColumnIndexOrThrow("image"));
                up.shop.shopage = cursor.getInt(cursor.getColumnIndexOrThrow("jiage"));
                Log.d("shopcarActivity","name:" + up.shop.name + "image:"+ up.shop.image + "age:" + up.shop.shopage );
                sp.add(up);


            }while (cursor.moveToNext());

        }
        for (int i = 0;i < listsize ; i++){
            View v = lf.inflate(R.layout.shoplist,gl,false);

            TextView name = v.findViewById(R.id.phone_name);
            name.setText(sp.get(i).shop.name);

            TextView age = v.findViewById(R.id.phone_age);
            age.setText(String.format("%s",sp.get(i).shop.shopage));


            CheckBox cb = v.findViewById(R.id.cb);
            cblist.add(cb);

            int cs = i;

            cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                    if (isChecked){
                        number += sp.get(cs).shop.shopage;
                        Log.d("shopcarActivity","y==="+ y + "当前选中的是" + sp.get(cs).shop.shopage);
                        Log.d("shopcarActivity","当前总额：" + number);
                        zj.setText(String.format("%s",number));
                    }
                    else {
                        number -= sp.get(cs).shop.shopage;
                        zj.setText(String.format("%s",number));
                    }
                }
            });



//            TextView num = v.findViewById(R.id.phone_num);
//            name.setText(sp.get(i).shop.name.s);

            ImageView im = v.findViewById(R.id.imagephone);
            int imid = getResources().getIdentifier(sp.get(i).shop.image,"drawable",getPackageName());
            im.setBackgroundResource(imid);
            gl.addView(v);

        }
        cursor.close();
        TextView zj = findViewById(R.id.zj);
        zj.setText(String.format("%s",number));

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.back){
            finish();
        }
        if (v.getId() == R.id.clear){
            Log.d("shopcarActivity","删除点击了" );
            myApplication.shopnamedb.delete("shopagename","user = ?",new String[]{MyApplication.uid});
            Log.d("shopcarActivity","删除操作" );
            recreate();

        }
    }
}