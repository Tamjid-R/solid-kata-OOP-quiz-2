package com.codurance.ocp;

/**
 * OCP – Open/Closed Principle
 *
 * VIOLATION: Employee.payAmount() used a switch on EmployeeType.
 *            Adding a new employee type required modifying this class.
 *
 * AFTER: Employee is an abstract class. Each subtype encapsulates its own
 *        pay calculation. Adding a new type means adding a new class –
 *        the existing code is never modified.
 */
public abstract class Employee {

    protected final int salary;
    protected final int bonus;

    Employee(int salary, int bonus) {
        this.salary = salary;
        this.bonus  = bonus;
    }

    public abstract int payAmount();
}
