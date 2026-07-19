package com.xyh.domain;

public class Dish {

    private Long id;

    private String name;

    private Double price;

    private String flavor;


    public Dish() {
    }

    public Dish(Long id, String name, Double price, String flavor) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.flavor = flavor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

}
