package com.jsp.mapping.OneToManyBidirectional;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class BankHdfc {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myBank")
    @SequenceGenerator(name = "myBank", allocationSize = 1, initialValue = 1)
    private int bId;

    private String bankName;
    private String address;

    @OneToMany(mappedBy = "bankHdfc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<AccountHdfc> accountHdfcs;

    public int getbId() {
        return bId;
    }

    public void setbId(int bId) {
        this.bId = bId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Set<AccountHdfc> getAccountHdfcs() {
        return accountHdfcs;
    }

    public void setAccountHdfcs(Set<AccountHdfc> accountHdfcs) {
        this.accountHdfcs = accountHdfcs;
    }
}