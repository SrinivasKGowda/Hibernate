package com.jsp.mapping.OneToManyUnidirection.Collage;

import jakarta.persistence.*;

@Entity
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "branchSequence")
    @SequenceGenerator(allocationSize = 1,initialValue = 1,name = "branchSequence")
    private int branchId;

    private String branchName;

    private int numberOfStudents;

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNumberOfStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    @Override
    public String toString() {
        return "Branch{" +
                "branchId=" + branchId +
                ", branchName='" + branchName + '\'' +
                ", numberOfStudents=" + numberOfStudents +
                '}';
    }
}
