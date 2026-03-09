package com.codurance.srp;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.stream.Collectors.toCollection;

/**
 * SRP – Single Responsibility Principle
 *
 * VIOLATION: AccountService was doing formatting AND printing.
 * StatementPrinter owns only the responsibility of printing a statement:
 * it delegates formatting to StatementFormatter and output to Console.
 */
public class StatementPrinter {

    private final Console console;
    private final StatementFormatter formatter;

    public StatementPrinter(Console console, StatementFormatter formatter) {
        this.console   = console;
        this.formatter = formatter;
    }

    public void print(List<Transaction> transactions) {
        console.printLine(formatter.header());

        final AtomicInteger balance = new AtomicInteger(0);
        transactions.stream()
                .map(t -> formatter.formatLine(t, balance.addAndGet(t.amount())))
                .collect(toCollection(LinkedList::new))
                .descendingIterator()
                .forEachRemaining(console::printLine);
    }
}
