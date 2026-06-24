package com.example.Bsecho.Arabic;
public class Category {
//     define id and name for categries
    private int id;
    private String name;
    // empty constructor
    public Category() {
    }
    //constructor, setter and getter for id and name
    public Category(String name, int id) {
        this.name = name;
        this.id = id;
    }


    public Category(String name) {
        this.name = name;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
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
        return getName();
    }
}