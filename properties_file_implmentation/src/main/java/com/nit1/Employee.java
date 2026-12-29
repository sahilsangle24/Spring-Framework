package com.nit1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

@Component("ForAllEmployee")
@Scope("prototype")
@PropertySource("classpath:com/nit/application1.properties")
public class Employee {

	@Bean
	public static PropertySourcesPlaceholderConfigurer propertyConfigurer() {
	    return new PropertySourcesPlaceholderConfigurer();
	}
	
    @Value("${Employee_name}")
    private String employeeName;

    @Value("${Employee_id}")
    private String employeeId;

    @Value("${Employee_exp}")
    private int employeeExp;

    @Value("${Employee_projectStatus}")
    private boolean allProjectStatus;

    @Value("${Employee_basicSalary}")
    private long employeeBasicSalary;

    public long getIncrementSalary() {

        if (allProjectStatus) {
            employeeBasicSalary = employeeBasicSalary + 100000;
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