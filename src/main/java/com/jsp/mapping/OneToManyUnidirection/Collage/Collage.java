package com.jsp.mapping.OneToManyUnidirection.Collage;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Collage {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "CollageSequence")
    @SequenceGenerator(allocationSize = 1,initialValue = 1,name ="CollageSequence" )
    private int collageCode;

    private String collageName;
    private  String address;

    @OneToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
     private List<Branch> branches = new ArrayList<Branch>();

    public int getCollageCode() {
        return collageCode;
    }

    public void setCollageCode(int collageCode) {
        this.collageCode = collageCode;
    }

    public String getCollageName() {
        return collageName;
    }

    public void setCollageName(String collageName) {
        this.collageName = collageName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Branch> getBranches() {
        return branches;
    }

    public void setBranches(List<Branch> branches) {
        this.branches = branches;
    }

    @Override
    public String toString() {
        return "Collage{" +
                "collageCode=" + collageCode +
                ", collageName='" + collageName + '\'' +
                ", address='" + address + '\'' +
                ", branches=" + branches +
                '}';
    }
}
