package com.example.zoo.model;

public class Animal {
    private int id;
    private String name;
    private String type;
    private int zooId;

    public Animal() {}

    public Animal(String name, String type, int zooId) {
        this.name = name;
        this.type = type;
        this.zooId = zooId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getZooId() { return zooId; }
}
