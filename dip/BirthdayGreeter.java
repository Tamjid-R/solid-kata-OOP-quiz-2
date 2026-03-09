package com.codurance.dip;

import java.time.MonthDay;

/**
 * DIP – BirthdayGreeter depends on the EmailSender INTERFACE, not on
 * the concrete ConsoleEmailSender.  The implementation is injected via
 * the constructor (constructor injection).
 */
public class BirthdayGreeter {

    private final EmployeeRepository employeeRepository;
    private final Clock clock;
    private final EmailSender emailSender;   // abstraction, not concrete class

    public BirthdayGreeter(EmployeeRepository employeeRepository,
                           Clock clock,
                           EmailSender emailSender) {
        this.employeeRepository = employeeRepository;
        this.clock              = clock;
        this.emailSender        = emailSender;
    }

    public void sendGreetings() {
        MonthDay today = clock.monthDay();
        employeeRepository.findEmployeesBornOn(today)
                .stream()
                .map(this::emailFor)
                .forEach(emailSender::send);
    }

    private Email emailFor(Employee employee) {
        String message = String.format("Happy birthday, dear %s!", employee.getFirstName());
        return new Email(employee.getEmail(), "Happy birthday!", message);
    }
}
