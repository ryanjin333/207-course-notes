# CSC207 written exercise solutions

## Chapter 3. UML and Java

### 1. Translate the account diagram into Java

`Account` is abstract. Both account classes extend it. Only `SavingsAccount` realizes `InterestBearing`. Each subclass constructor calls `super(balance)` because `Account` has a constructor that takes a balance.

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException();
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void addInterest() {
    }
}
```

### 2. Translate the vehicle code into UML

The [completed vehicle diagram](../plantuml/exercises/vehicles-uml-starter.puml) uses solid lines with hollow triangle arrowheads for `Car` extending `Vehicle` and `ElectricCar` extending `Car`. It uses a dashed line with a hollow triangle for `ElectricCar` implementing `Chargeable`. The diagram marks `Vehicle` and its `maxSpeed` operation abstract. Visibility is `#` for `make`, `-` for `batteryLevel`, and `+` for the public operations and constructors.

## Chapter 8. Program specification

### 1. Analyze the library requirements

| Noun or phrase | Design choice |
| --- | --- |
| Library, catalogue | `Library` coordinates the use cases. `Catalogue` stores and looks up items by catalogue number. |
| Item, reference-only item | `Item` holds the shared metadata. `ReferenceItem` is an item without borrowing behavior. |
| Book, DVD | Values of `ItemFormat` on `LendableItem`. The format determines the 21-day or 7-day loan period. |
| Title, catalogue number, member number | Fields on `Item` and `Member`. |
| Member, librarian | Separate classes with distinct responsibilities. The requirements give no shared state or behavior that calls for a superclass. |
| Loan, hold, late fee | Each is a record with relationships or state that the library needs to remember. |
| Three weeks, one week | Loan-period values supplied by the format. |

| Verb phrase | Responsibility |
| --- | --- |
| Log in with a member number | `Library` finds the member by number. |
| Borrow an item | `Library` checks for an active loan and records a new `Loan` with a due date based on the item's period. |
| Place a hold | `Library` looks up the item, checks that a loan is active, and records a `Hold` linking the member to the item. |
| Add an item to the catalogue | `Librarian` requests the addition. `Catalogue` enforces unique catalogue numbers. |
| Waive a late fee | `Librarian` requests the waiver. `LateFee` records that it was waived. |

`LendableItem` and `ReferenceItem` inherit shared metadata from `Item`. Only `LendableItem` implements `Borrowable`, whose operation supplies the loan period. A separate subclass for each format would make more sense if books and DVDs later acquired different behavior beyond the loan-period value. See the [completed library diagram](../plantuml/exercises/library-uml-starter.puml).

### 2. Walk through placing a hold

1. The signed-in `Member` requests a hold using the catalogue number. `Library` receives the member and the number.
2. `Library` asks `Catalogue` to find the item and verifies it is lendable.
3. `Library` searches its loan records for that item. `Loan.isActive()` evaluates whether the loan has been returned. An overdue loan is still active until the item is returned.
4. `Library` creates and retains a `Hold` linking the `Member` and the `LendableItem`, with the date it was placed. The system confirms the hold. If no active loan exists, it rejects the request without creating a hold.

An item could store its current loan, which makes availability quick to answer from the item. That reference would need to update consistently when the item is borrowed or returned. With `Library` finding the active loan from loan records, the same records answer availability and preserve history. The lookup may need an index as the collection grows. This design uses the loan records.

### 3. Reserve a study room

- **Use case** — Reserve a study room.
- **Primary actor** — Student.
- **Preconditions** — The student is signed in and has selected a room, date, and time.
- **Trigger** — The student submits the reservation request.
- **Success outcome** — A reservation for that student and slot is saved. The student sees confirmation, and another overlapping reservation for the same room cannot be accepted.

**Main success scenario**

1. The student submits the selected room, date, and time.
2. The system checks that the requested slot is valid and still available.
3. The system records the reservation, ensuring that the availability check and reservation cannot allow two students to book overlapping slots.
4. The system displays the reservation confirmation.

**Extension 2a or 3a.** The room is no longer available at submission or when the system tries to save. The system tells the student the slot was taken and allows them to pick another time. The student's request creates no reservation.

**Extension 2b.** The selected time has already passed. The system asks for a future time. No reservation is created.

## Chapter 9. SOLID

### 9.3. Java features and SOLID

- **Parent constructors and LSP.** A subclass must initialize its superclass, which lets the superclass establish its invariants. LSP also requires the subclass's observable behavior to honor the superclass contract.
- **Generics and OCP.** A generic algorithm can support new element types without modifying its implementation. A bound such as `T extends Comparable<T>` states what behavior the algorithm needs.
- **Private fields and SRP.** Encapsulation lets a class own changes to its representation and enforce its own rules. The class still needs a cohesive responsibility.
- **Interface reference types and DIP.** A controller or manager can depend on a purpose-specific interface while the concrete implementation is supplied from outside. Narrow interfaces also help with ISP because each client can receive just the operations it uses.

### 9.4. The report class

The clearest violation is **SRP**. Generating report text, writing to disk, and sending email have separate reasons to change. Keep report generation in `Report` and move delivery into `ReportFileWriter` and `ReportEmailer`. A caller that needs interchangeable delivery can depend on a small `ReportOutput` interface implemented by both.
