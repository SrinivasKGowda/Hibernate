package com.jsp.mapping.OneToManyUnidirection.Bank;

import jakarta.persistence.*;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "myAccountSequence")
    @SequenceGenerator(allocationSize = 1,initialValue = 101,name = "myAccountSequence")
    private long accountNumber;
    private String name;
    private double balence;

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalence() {
        return balence;
    }

    public void setBalence(double balence) {
        this.balence = balence;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", name='" + name + '\'' +
                ", balence=" + balence +
                '}';
    }
}
