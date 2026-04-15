package com.yurii.pavlenko.hr.roles;

import com.yurii.pavlenko.hr.Employee;

/**
 * A new role added to the system to demonstrate scalability.
 */
public class Tester extends Employee {

    @Override
    public void work() {
        System.out.println("Tester is searching for bugs.");
    }
}