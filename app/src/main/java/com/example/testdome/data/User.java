package com.example.testdome.data;

public class User {
    public int id;
    public String user;
    public String pass;

    public User() {
        this.id = 0;
        this.user = null;
        this.pass = null;
    }

    public int getid(){
        return this.id;
    }
    public String getuser(){
        return this.user;
    }

    public String getpass(){
        return this.pass;
    }


}

