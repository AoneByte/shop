package com.example.testdome;
import com.example.testdome.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText user ;
    private EditText pass;
    private CheckBox cb_jz;

    private Button btn_wj;
    private Button btn_login;

    private Button btn_register;

    private int checkboxbool = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        user = findViewById(R.id.user_text);

        pass = findViewById(R.id.pass_text);

        cb_jz = findViewById(R.id.jz_pass);

        btn_wj = findViewById(R.id.wj_btn);
        btn_wj.setOnClickListener(this);


        btn_login = findViewById(R.id.btn_log_in);
        btn_login.setOnClickListener(this);

        btn_register = findViewById(R.id.btn_register);
        btn_register.setOnClickListener(this);


        getUserdata();


    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.wj_btn) {
            Log.d("LoginActivity","忘记密码按钮被点击了");
            ShowWjPass();

        }
        if (v.getId() == R.id.btn_log_in){
            Log.d("LoginActivity","登录按钮被点击了");
            MyApplication myapp = (MyApplication)getApplication();
            SQLiteDatabase db = myapp.getSqldb();
            String name  = user.getText().toString();
            String pass_t = pass.getText().toString();
            Log.d("LoginActivity","当前输入的账号:" + name + "当前输入的密码 ：" + pass_t);

            Cursor cursor = db.rawQuery("select * from users where name = ?",new String[]{name});
            if(cursor.moveToFirst() && cursor != null){
                String n =  cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String p =  cursor.getString(cursor.getColumnIndexOrThrow("pass"));
                if (pass_t.equals(p)){
                    MyApplication.uid = n;
                    Toast.makeText(this,"登录成功 欢迎你" + n ,Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(this, shopActivity.class);
                    startActivity(intent);
                    inputkeyhide(v);
                    if (getCheckboxbool() == 0){
                        setcheckbox(name,pass_t);
                    }
                    Log.d("LoginActivity","name：" + n+ "pass ：" + p);

                }
                else {
                    Toast.makeText(this,"登录失败账号或者密码错误",Toast.LENGTH_LONG).show();
                }

            }


            cursor.close();




        }
        if(v.getId() == R.id.btn_register){
            Log.d("LoginActivity","注册按钮被点击了");
            Intent intent = new Intent(this,Activity_wjpass.class);
            startActivity(intent);
        }
    }

    private void ShowWjPass(){
        Dialog dlg = new Dialog(this);
        dlg.setContentView(R.layout.layout_wj);
        dlg.setCanceledOnTouchOutside(false);
        EditText dig_user = dlg.findViewById(R.id.user);
        EditText dig_pass = dlg.findViewById(R.id.pass);
        EditText dig_pass2 = dlg.findViewById(R.id.pass_2);

        if (!user.getText().isEmpty()){
            Log.d("Dlg",user.getText().toString());
            dig_user.setText(user.getText().toString());
            dig_user.setEnabled(false);
        }
        dlg.findViewById(R.id.btn_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (!dig_pass.getText().toString().equals(dig_pass2.getText().toString())){
                    Toast.makeText(dlg.getContext(),"密码输入不一致",Toast.LENGTH_SHORT).show();
                }

            }
        });
        dlg.findViewById(R.id.btn_off).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dlg.cancel();
            }
        });

        dlg.show();
    }

    private void inputkeyhide(View view){
        InputMethodManager im = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
        if (im != null){
            im.hideSoftInputFromWindow(view.getWindowToken(),0);
        }
    }

    private int getCheckboxbool(){
        if (cb_jz.isChecked()){
            Log.d("LoginActivity","记住密码选中状态");
            return 0;
        }
        Log.d("LoginActivity","记住密码未被选中状态");
        return 1;
    }

    private void setcheckbox(String name,String pass){
        MyApplication my = (MyApplication)getApplication();
        SharedPreferences.Editor editor = my.sj.edit();
        editor.putString("name",name);
        editor.putString("pass",pass);
        editor.apply();
    }

    private void getUserdata(){
        MyApplication my = (MyApplication)getApplication();
        String str = my.sj.getString("name","");
        String ps = my.sj.getString("pass","");
        if (str.isEmpty()){
            return;
        }
        user.setText(str);
        pass.setText(ps);
    }

}