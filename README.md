# SOLID Kata – Refactored

This repository is a refactored version of [solid-kata](https://github.com/jahs-es/solid-kata).  
Each of the five sub-projects demonstrates **one SOLID principle**, showing the original violation and the corrected design.

---

## 1. SRP – Single Responsibility Principle (`srp/`)

### Violation
`AccountService` had **three reasons to change**:
- Managing transactions (deposit / withdraw)
- Formatting statement lines (date & number formatting)
- Printing output to the console

### Fix
| New class | Responsibility |
|---|---|
| `AccountService` | Coordinates deposits, withdrawals, and delegates printing |
| `StatementFormatter` | Formats dates and numbers into statement lines |
| `StatementPrinter` | Iterates transactions and sends formatted lines to `Console` |

Each class now has **exactly one reason to change**.

---

## 2. OCP – Open/Closed Principle (`ocp/`)

### Violation
`Employee.payAmount()` used a `switch` statement on `EmployeeType`.  
Adding a new employee type required **modifying** the existing `Employee` class.

### Fix
- `Employee` becomes an **abstract class** with an abstract `payAmount()`.
- `Engineer` and `Manager` are concrete subclasses that each encapsulate their own pay logic.
- Adding a new employee type (e.g., `Contractor`) only requires **adding a new class** – existing code is never modified.
- `EmployeeType` enum is removed; the type is now encoded in the class hierarchy.

---

## 3. LSP – Liskov Substitution Principle (`lsp/`)

### Violation
`Vehicle` declared both `fillUpWithFuel()` and `chargeBattery()` as abstract methods.  
- `PetrolCar.chargeBattery()` threw `UnsupportedOperationException`  
- `ElectricCar.fillUpWithFuel()` threw `UnsupportedOperationException`  

Substituting either subclass wherever a `Vehicle` was expected could **crash at runtime**.

### Fix
- `Vehicle` retains only behaviour all vehicles share: `startEngine()` / `stopEngine()`.
- Two **capability interfaces** are introduced:
  - `Refuellable` → `fillUpWithFuel()`
  - `Rechargeable` → `chargeBattery()`
- `PetrolCar` implements `Refuellable`; `ElectricCar` implements `Rechargeable`.
- `FillingStation` methods accept the **interface type**, not `Vehicle`, so no `instanceof` checks are needed.

---

## 4. ISP – Interface Segregation Principle (`isp/`)

### Violation
The single `Animal` interface forced **all** implementors to declare `fly()`, `run()`, and `bark()`:
- `Dog` had an empty `fly()` body.
- `Bird` had an empty `bark()` body.

### Fix
The fat `Animal` interface is split into three focused interfaces:

| Interface | Method |
|---|---|
| `Flyable` | `fly()` |
| `Runnable` | `run()` |
| `Barkable` | `bark()` |

- `Bird` implements `Flyable` and `Runnable` only.
- `Dog` implements `Runnable` and `Barkable` only.
- No class is forced to implement methods it does not use.

---

## 5. DIP – Dependency Inversion Principle (`dip/`)

### Violation
`BirthdayGreeter.sendGreetings()` created a `new EmailSender()` inline:
```java
.forEach(email -> new EmailSender().send(email));
```
The **high-level policy** (`BirthdayGreeter`) depended directly on the **low-level detail** (`EmailSender` concrete class).  
It was impossible to test or swap the sender without changing `BirthdayGreeter`.

### Fix
- `EmailSender` is converted to an **interface** (the abstraction).
- `ConsoleEmailSender` is the concrete implementation (the detail).
- `BirthdayGreeter` receives an `EmailSender` via **constructor injection**.
- Tests inject a Mockito mock `EmailSender` – no `System.out` capture needed.

---

## Project Structure

```
solid-kata/
├── srp/   Single Responsibility Principle
├── ocp/   Open/Closed Principle
├── lsp/   Liskov Substitution Principle
├── isp/   Interface Segregation Principle
└── dip/   Dependency Inversion Principle
```

## Build

```bash
# Build all modules from root
mvn clean verify

# Build a single module
cd srp && mvn clean verify
```
