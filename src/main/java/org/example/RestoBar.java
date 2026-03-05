package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity(name = "Srini")
public class RestoBar {

    @Id
    private  int id;

   @Column(name = "OwnerName")
    private String name;

    @Column(unique = true)
    private String menu;

    @Column(length = 35)
    private  String location;

    @Column(nullable = false)
    private  long MobileNum;

    @Column(updatable = false,name = "orderItems")
    private String order;

    @CreationTimestamp
    private Date orderPlaced;

    @UpdateTimestamp
    private Date status;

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

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public long getMobileNum() {
        return MobileNum;
    }

    public void setMobileNum(long mobileNum) {
        MobileNum = mobileNum;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public Date getOrderPlaced() {
        return orderPlaced;
    }

    public void setOrderPlaced(Date orderPlaced) {
        this.orderPlaced = orderPlaced;
    }

    public Date getStatus() {
        return status;
    }

    public void setStatus(Date status) {
        this.status = status;
    }
}
