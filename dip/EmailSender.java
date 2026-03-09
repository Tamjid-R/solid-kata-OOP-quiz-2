package com.codurance.dip;

/**
 * DIP – Dependency Inversion Principle
 *
 * VIOLATION: BirthdayGreeter instantiated EmailSender directly with
 *            `new EmailSender()` inside sendGreetings().  The high-level
 *            policy (BirthdayGreeter) depended on a concrete low-level
 *            detail (EmailSender).  It was impossible to substitute a
 *            different sender without changing BirthdayGreeter.
 *
 * AFTER: EmailSender is now an interface (abstraction).  BirthdayGreeter
 *        depends only on this interface; the concrete implementation
 *        (ConsoleEmailSender) is injected from outside.
 */
public interface EmailSender {
    void send(Email email);
}
