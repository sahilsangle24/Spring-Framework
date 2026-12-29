package com.nit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("ForAllEmployee")
@Scope("prototype")
public class Employee {

    private String employeeName;
    private String employeeId;
    private int employeeExp;
    private boolean allProjectStatus;
    private long employeeBasicSalary;

    @Value("prashant")
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    @Value("NIT0005")
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    @Value("8")
    public void setEmployeeExp(int employeeExp) {
        this.employeeExp = employeeExp;
    }

    @Value("true")
    public void setAllProjectStatus(boolean allProjectStatus) {
        this.allProjectStatus = allProjectStatus;
    }

    @Value("50000")
    public void setEmployeeBasicSalary(long employeeBasicSalary) {
        this.employeeBasicSalary = employeeBasicSalary;
    }

    public long getIncrementSalary() {
        if (allProjectStatus)
            employeeBasicSalary = employeeBasicSalary + 100000;

        return employeeBasicSalary;
    }

    @Override
    public String toString() {
        return "Employee [employeeName=" + employeeName
                + ", employeeId=" + employeeId
                + ", employeeExp=" + employeeExp
                + ", allProjectStatus=" + allProjectStatus
                + ", employeeBasicSalary=" + employeeBasicSalary + "]";
    }
}