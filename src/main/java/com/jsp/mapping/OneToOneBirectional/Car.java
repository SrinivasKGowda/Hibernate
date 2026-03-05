package com.jsp.mapping.OneToOneBirectional;

import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myCar_seq")
    @SequenceGenerator(name = "myCar_seq", allocationSize = 1, initialValue = 1)
    private int cId;

    private String brand;
    private String color;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn
    private Engine engine;

    public int getcId() {
        return cId;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
}