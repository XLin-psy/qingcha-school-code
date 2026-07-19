package com.qst.hellocommon;
public class Result {
    private int code;
    private String description;
    public Result(){}
    public Result(int code,String description){
        this.code=code;
        this.description=description;
    }

    public int getCode(){return code;}
    public String getDescription(){return description;}
    public void setCode(int code){this.code=code;}
    public void setDescription(String description){this.description=description;}

}
