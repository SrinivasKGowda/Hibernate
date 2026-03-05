package com.jsp.mapping.OneToManyUnidirection.Bank;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Bank {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "myBankSequence")
    @SequenceGenerator(allocationSize = 1,initialValue = 1,name = "myBankSequence")
    private int id;
    private String name;
    private  String branch;

    @OneToMany
    private List<Account> accounts;

    public int getId() {
        return id;
    }

    public void setId() {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", accounts=" + accounts +
                '}';
    }
}
