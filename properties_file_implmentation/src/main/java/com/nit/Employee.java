package com.nit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("ForAllEmployee")
@Scope("prototype")
public class Employee {

    @Value("#{myprops.Employee_name}")
    private String employeeName;

    @Value("#{myprops.Employee_id}")
    private String employeeId;

    @Value("#{myprops.Employee_exp}")
    private int employeeExp;

    @Value("#{myprops.Employee_projectStatus}")
    private boolean allProjectStatus;

    @Value("#{myprops.Employee_basicSalary}")
    private long employeeBasicSalary;

    public long getIncrementSalary() {

        if (allProjectStatus) {
            employeeBasicSalary += 100000;
        }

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