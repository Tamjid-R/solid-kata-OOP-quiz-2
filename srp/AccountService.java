package com.codurance.srp;

/**
 * SRP – Single Responsibility Principle
 *
 * BEFORE: AccountService handled transaction management AND statement
 *         formatting AND printing – three reasons to change.
 *
 * AFTER:  AccountService has one responsibility: coordinate deposits,
 *         withdrawals, and delegating statement printing.
 *         Formatting → StatementFormatter
 *         Printing   → StatementPrinter
 */
public class AccountService {

    private final TransactionRepository transactionRepository;
    private final Clock clock;
    private final StatementPrinter statementPrinter;

    public AccountService(TransactionRepository transactionRepository,
                          Clock clock,
                          Console console) {
        this.transactionRepository = transactionRepository;
        this.clock                 = clock;
        this.statementPrinter      = new StatementPrinter(console, new StatementFormatter());
    }

    public void deposit(int amount) {
        transactionRepository.add(new Transaction(clock.today(), amount));
    }

    public void withdraw(int amount) {
        transactionRepository.add(new Transaction(clock.today(), -amount));
    }

    public void printStatement() {
        statementPrinter.print(transactionRepository.all());
    }
}
