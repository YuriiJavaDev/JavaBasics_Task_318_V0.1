package com.yurii.pavlenko.app;

import com.yurii.pavlenko.hr.Employee;
import com.yurii.pavlenko.hr.roles.Manager;
import com.yurii.pavlenko.hr.roles.Developer;
import com.yurii.pavlenko.hr.roles.Tester;

/**
 * Entry point for demonstrating the evolved, scalable HR system.
 */
public class HRSystemEvolutionLauncher {

    public static void main(String[] args) {
        // Updated team with the new specialist
        Employee[] team = {
                new Manager(),
                new Developer(),
                new Tester()
        };

        // This code didn't change at all! Polymorphism does the work.
        for (Employee employee : team) {
            employee.work();
        }
    }
}