package com.example.zoo.model;

public class Zookeeper {
    private int id;
    private String name;
    private int zooId;

    public Zookeeper() {}

    public Zookeeper(String name, int zooId) {
        this.name = name;
        this.zooId = zooId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getZooId() { return zooId; }
}
