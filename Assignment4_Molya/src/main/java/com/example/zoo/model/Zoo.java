package com.example.zoo.model;

public class Zoo {
    private int id;
    private String name;
    private String location;

    public Zoo() {}

    public Zoo(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
}
