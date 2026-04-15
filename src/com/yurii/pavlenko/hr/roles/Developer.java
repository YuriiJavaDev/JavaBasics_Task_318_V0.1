package com.yurii.pavlenko.hr.roles;

import com.yurii.pavlenko.hr.Employee;

public class Developer extends Employee {
    @Override
    public void work() {
        System.out.println("Developer is writing code.");
    }
}