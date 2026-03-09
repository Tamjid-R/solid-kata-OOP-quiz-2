package com.codurance.srp;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * SRP – Single Responsibility Principle
 *
 * VIOLATION: AccountService was responsible for (1) transaction logic AND
 * (2) formatting statement lines. Formatting is extracted here so each class
 * has exactly one reason to change.
 */
public class StatementFormatter {

    private static final String DATE_FORMAT   = "dd/MM/yyyy";
    private static final String AMOUNT_FORMAT = "#.00";

    public String header() {
        return "DATE | AMOUNT | BALANCE";
    }

    public String formatLine(Transaction transaction, int balance) {
        return MessageFormat.format("{0} | {1} | {2}",
                formatDate(transaction.date()),
                formatNumber(transaction.amount()),
                formatNumber(balance));
    }

    private String formatDate(LocalDate date) {
        return DateTimeFormatter.ofPattern(DATE_FORMAT).format(date);
    }

    private String formatNumber(int amount) {
        return new DecimalFormat(AMOUNT_FORMAT,
                DecimalFormatSymbols.getInstance(Locale.UK)).format(amount);
    }
}
