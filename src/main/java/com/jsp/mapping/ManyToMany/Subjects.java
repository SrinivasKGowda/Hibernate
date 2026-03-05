package com.jsp.mapping.ManyToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Subjects {

    @Id
    private int subCode;
    private  String subName;

    public int getSubCode() {
        return subCode;
    }

    public void setSubCode(int subCode) {
        this.subCode = subCode;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }
}
