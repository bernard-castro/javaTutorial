package com.company.infosys;

import java.util.List;

public class Bank {

    public String issc;
    public List<String> branches;

    public Bank(String issc, List<String> branches) {
        super();
        this.issc = issc;
        this.branches = branches;
    }

    public String getIssc() {
        return issc;
    }

    public List<String> getBranches() {
        return branches;
    }

}
