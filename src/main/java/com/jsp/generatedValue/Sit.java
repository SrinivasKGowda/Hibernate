package com.jsp.generatedValue;

import jakarta.persistence.*;

@Entity
public class Sit
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "mySITSequence")
    @SequenceGenerator(name = "mySITSequence",allocationSize = 2,initialValue = 100)
    private int id;
    private String name;
    private String location;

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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
