package com.xyh.domain;

public class DishTable {

    private Long id;

    private String location;

    private String available;

    private String num;


    public DishTable() {
    }

    public DishTable(Long id, String location, String available, String num) {
        this.id = id;
        this.location = location;
        this.available = available;
        this.num = num;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAvailable() {
        return available;
    }

    public void setAvailable(String available) {
        this.available = available;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

}
