package com.java.review.sccadvent.algorithms.fileparser;

import java.util.List;

public class Employee {
    /**
     * Employee ID
     */
    private int employeeId;
    /**
     * Company Name
     */
    private String companyName;
    /**
     * Department Name
     */
    private String departmentName;
    private Name name;
    /**
     * EmployeeID
     */
    private boolean isManager;
    /**
     * EmployeeID
     */
    private List<Integer> directReportIds;

    public int getEmployeeId() {
        return employeeId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Name getEmployeeName() {
        return name;
    }

    public boolean isManager() {
        return isManager;
    }

    public List<Integer> getDirectReportIds() {
        return directReportIds;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setEmployeeName(Name name) {
        this.name = name;
    }

    public void setManager(boolean manager) {
        isManager = manager;
    }

    public void setDirectReportIds(List<Integer> directReportIds) {
        this.directReportIds = directReportIds;
    }

}
