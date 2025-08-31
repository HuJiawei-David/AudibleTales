package org.example.springboot_1.controller;

public class Object {
    private String name;
    private int age;
    private String id;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId(){
        return id;
    }
}