package com.others.versioncomparison.version15;

import java.time.LocalDate;
import java.util.Date;

public class PatternMatchingTypeChecks {
    static void main() {
        LocalDate localDate = LocalDate.of(2023, 1, 1);
        Person person = new Person("John", 23, "San Francisco", new Date(localDate.toEpochDay()));
        if (person instanceof Employee) {
            Employee employee = (Employee) person;
            Date hireDate = employee.getHireDate();
            //...
        }

        if (person instanceof Employee employee) {
            Date hireDate = employee.getHireDate();
            //...
        }

        if (person instanceof Employee employee && employee.getYearsOfService() > 5) {
            //...
        }
    }
}
