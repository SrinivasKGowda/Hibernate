package com.jsp.mapping.OneToOneBirectional;

import jakarta.persistence.*;

@Entity
public class Engine {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myEngine_seq")
    @SequenceGenerator(name = "myEngine_seq", allocationSize = 1, initialValue = 101)
    private int eId;

    private int cc;
    private int model;

    @OneToOne(mappedBy = "engine")
    private Car car;

    public int geteId() {
        return eId;
    }

    public void seteId(int eId) {
        this.eId = eId;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}