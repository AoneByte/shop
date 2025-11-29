package com.example.testdome;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ContentView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.testdome.data.User;

public class Activity_wjpass extends AppCompatActivity {

    private EditText user;
    private EditText pass;

    private EditText pass2;

    private Button login_in;
    private Button exit;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wjpass);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        user = findViewById(R.id.text_name);
        pass = findViewById(R.id.text_pass);
        pass2 = findViewById(R.id.text_pass2);

        findViewById(R.id.login_btn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if(!pass.getText().toString().equals(pass2.getText().toString())){
                    Toast.makeText(Activity_wjpass.this,"两次密码不一致，请重新输入",Toast.LENGTH_LONG).show();
                }
                User u = new User();
                u.user = user.getText().toString();
                u.pass = pass.getText().toString();
                if(getusernamebool(u) == 0){
                    Toast.makeText(Activity_wjpass.this,"该用户名已经被使用了",Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(Activity_wjpass.this,"注册成功",Toast.LENGTH_LONG).show();
                    finish();
                }


            }
        });
        findViewById(R.id.exit_btn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
    private int getusernamebool(User name){
        MyApplication myapp = (MyApplication)getApplication();
        SQLiteDatabase db = myapp.getSqldb();
        String data = name.user.toString();
        Cursor corsor =  db.rawQuery("select name from users where name= ? ",new String[]{data});
        if (corsor.moveToFirst()){
            corsor.close();

            return 0;

        }
        else {
            ContentValues values = new ContentValues();
            values.put("name",name.user.toString());
            values.put("pass",name.pass.toString());

            db.insert("users",null,values);
            corsor.close();
            return 1;
        }
    }
}