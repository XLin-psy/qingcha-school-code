package com.pizza.pojo;

import java.util.Objects;


public class ComboItem {
    private Integer id;
    private String name;

    public ComboItem(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ComboItem comboItem = (ComboItem)o;
        return Objects.equals(id, comboItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
