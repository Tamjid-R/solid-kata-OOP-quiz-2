package com.codurance.dip;

/**
 * DIP – Concrete low-level implementation.
 * Prints emails to stdout.  Can be swapped for an SMTP implementation
 * without touching BirthdayGreeter.
 */
public class ConsoleEmailSender implements EmailSender {

    @Override
    public void send(Email email) {
        System.out.print("To:" + email.getTo()
                + ", Subject: " + email.getSubject()
                + ", Message: "  + email.getMessage());
    }
}
