package com.jsp.mapping.OneToManyBidirectional;


import jakarta.persistence.*;

@Entity
public class AccountHdfc {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "myBankAcc")
    @SequenceGenerator(allocationSize = 1,initialValue = 101,name = "myBankAcc")
    private  int accNumber;
    private String name;
    private double balence;

    @ManyToOne
    @JoinColumn
    private BankHdfc bankHdfc;

    public int getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(int accNumber) {
        this.accNumber = accNumber;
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

    public BankHdfc getBankHdfc() {
        return bankHdfc;
    }

    public void setBankHdfc(BankHdfc bankHdfc) {
        this.bankHdfc = bankHdfc;
    }
}
