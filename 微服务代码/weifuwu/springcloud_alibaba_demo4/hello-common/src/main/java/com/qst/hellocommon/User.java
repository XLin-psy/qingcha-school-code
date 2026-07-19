package com.qst.hellocommon;
public class User {
    private int id;
    private Name name;

    public User(){}
    public User(int id,Name name){
        this.id=id;
        this.name=name;
    }
    public int getId(){return id;}
    public Name getName(){return name;}
    public void setId(int id){this.id=id;}
    public void setName(Name name){this.name=name;}
}
