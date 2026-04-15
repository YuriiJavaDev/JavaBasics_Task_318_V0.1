package com.yurii.pavlenko.hr.roles;

import com.yurii.pavlenko.hr.Employee;

public class Manager extends Employee {
    @Override
    public void work() {
        System.out.println("Manager is holding a meeting");
    }
}