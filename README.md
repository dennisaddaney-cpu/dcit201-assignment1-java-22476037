# dcit201-assignment1-java-22476037
Object-Oriented Programming Principles in Java

QUESTION 1
# Mobile Money Wallet System

## Project Description

This project implements a simple Mobile Money (MoMo) Wallet System using Java. It allows users to manage their mobile money accounts by performing deposits, withdrawals, transfers and PIN changes.

The project demonstrates the concept of Encapsulation in Object-Oriented Programming (OOP).

## Classes Used

### 1. MoMoWallet.java

This is the main class that defines the mobile money wallet.

It contains the following private attributes:

- ownerName: Stores the wallet owner's name.
- phoneNumber: Stores the owner's phone number.
- pin: Stores the wallet security PIN.
- balance: Stores the available wallet balance.
- withdrawnToday: Tracks the total amount withdrawn in a day.
- transactionCount: Tracks the number of successful transactions.

### Main Methods

**Constructor**

Initializes a new wallet and validates the phone number and PIN.

**deposit(double amount)**

Allows users to add money to their wallet. It rejects zero and negative amounts.

**withdraw(double amount, String pin)**

Allows users to withdraw money after checking:
- Correct PIN.
- Valid withdrawal amount.
- Sufficient wallet balance.
- Daily withdrawal limit of GHS 5,000.

**transfer(MoMoWallet to, double amount, String pin)**

Transfers money from one wallet to another. It checks the receiver, validates the amount and PIN, and ensures the transfer is successful.

**changePin(String oldPin, String newPin)**

Allows users to change their PIN after verifying the old PIN and validating the new PIN.

**Getter Methods**

Provide controlled access to wallet information, including the owner's name, phone number, balance and transaction count.

**getMaskedPhone()**

Hides part of the owner's phone number for privacy.

**toString()**

Returns a formatted summary of the wallet owner's name, masked phone number and balance.

## 2. WalletTest.java

This class contains the main method used to test the MoMoWallet class.

It creates two wallet objects and tests the following operations:

1. Creating two mobile money wallets.
2. Making a valid deposit.
3. Attempting an invalid deposit.
4. Withdrawing money with an incorrect PIN.
5. Making a successful withdrawal.
6. Transferring money between two wallets.
7. Attempting to withdraw more than the available balance.
8. Testing the daily withdrawal limit.
9. Changing the wallet PIN.
10. Withdrawing money using the new PIN.
11. Testing an invalid phone number.
12. Displaying the final wallet details and transaction counts.

## Object-Oriented Programming Concepts Demonstrated

### Encapsulation

The wallet attributes are declared private to prevent direct access from other classes.

Public methods are provided to perform operations and retrieve information safely.

### Constructors

The constructor initializes wallet objects and validates important information before creating them.

### Static and Final Variables

The DAILY_LIMIT variable is declared static and final because the daily withdrawal limit is shared by all wallet objects and should not be changed.

### Data Validation

The system validates phone numbers, PINs and transaction amounts to prevent invalid operations.

### Exception Handling

IllegalArgumentException is used when an invalid phone number or PIN is provided during wallet creation.

The try-catch block in WalletTest.java handles the invalid phone number exception.

### Method Overriding

The toString() method is overridden to display wallet information in a readable format.

## How to Compile and Run

Make sure both Java files are saved in the same folder.

Open the terminal in VS Code and run:

```bash
javac MoMoWallet.java WalletTest.java
```

Then execute:

```bash
java WalletTest
```

## Expected Outcome

When the program runs successfully, it displays the results of the wallet operations, including successful and unsuccessful transactions, PIN changes, error handling, final wallet balances and transaction counts.

## Conclusion

The Mobile Money Wallet System demonstrates how encapsulation can be used to protect sensitive wallet information and control access to important operations.

It also demonstrates constructors, getters, validation, exception handling, static and final variables, and method overriding in Java.





# QUESTION 2 

INHERITANCE (TRANSPORT FARES)

## 1. Introduction

This project demonstrates inheritance and polymorphism
in Java by developing a transport fare calculation
system for different types of vehicles.

The system consists of a parent class called Vehicle
and four subclasses: Trotro, Taxi, IntercityBus and VipBus.

## 2. Class Hierarchy

The class hierarchy is represented below:

```text
                    Vehicle
                   /   |    \
                  /    |     \
             Trotro   Taxi   IntercityBus
                                |
                                |
                              VipBus
```

## 3. Description of Classes

### Vehicle
Vehicle is the parent class. It contains the common
properties and methods shared by all vehicles.

These include registration number, capacity, base fare,
fare calculation and vehicle details.

### Trotro
Trotro extends Vehicle and introduces a route.
It calculates fares using GHS 0.80 per kilometre.

### Taxi
Taxi extends Vehicle and has a fixed capacity of four.
It charges an additional 20% when air-conditioned.

### IntercityBus
IntercityBus extends Vehicle and introduces a company
name. It uses the normal fare calculation inherited
from Vehicle.

### VipBus
VipBus extends IntercityBus and introduces Wi-Fi
availability. It charges 1.5 times the normal
IntercityBus fare.

## 4. Inheritance

Inheritance allows a class to acquire accessible
properties and methods from another class.

The subclasses use the extends keyword to inherit
from their parent classes.

The super() keyword calls the parent constructor
to initialize inherited properties.

## 5. Method Overriding

Method overriding occurs when a subclass provides
its own implementation of a method inherited
from its parent class.

The following methods are overridden:

- Trotro: calculateFare() and getDetails().
- Taxi: calculateFare() and getDetails().
- IntercityBus: getDetails().
- VipBus: calculateFare() and getDetails().

The @Override annotation is used to identify
overridden methods.

## 6. Polymorphism

Polymorphism is demonstrated by storing different
vehicle objects inside a Vehicle array.

Although the objects are stored using the parent
class reference, Java executes the appropriate
overridden method belonging to each object.

## 7. Final Method Experiment

I attempted to override getRegistrationNumber()
inside the Taxi class.

The attempted code was:

```java
@Override
public String getRegistrationNumber() {
    return "Modified Registration";
}
```

### Compiler Error

The compiler reports an error similar to:

```text
Cannot override the final method from Vehicle
```

### Explanation

The getRegistrationNumber() method was declared
using the final keyword in the Vehicle class.

In Java, a final method cannot be overridden
by subclasses.

Therefore, Taxi cannot provide its own implementation
of this method.

This demonstrates the purpose of the final keyword
in Java inheritance.

## 8. Conclusion

The project demonstrates how inheritance reduces
code duplication and allows related classes to share
common properties and methods.

It also demonstrates method overriding, constructor
chaining, the use of super(), final methods and
runtime polymorphism.




# Question 3: Polymorphism (Staff Payroll)

## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method
overloading in the Payroll class.

The calculateBonus() method has two versions:

1. calculateBonus(Employee e) calculates a 10% bonus.
2. calculateBonus(Employee e, double percent) calculates
   a bonus using a specified percentage.

Java determines which method to execute based on the
arguments supplied.

## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method
overriding.

HourlyEmployee and CommissionEmployee override the
calculatePay() method to provide their own pay calculations.

The employee subclasses also override getRole() to
return their respective roles.

Intern overrides only getRole() and inherits
calculatePay() from Employee.

## Why Each Employee Prints the Correct Role

All employees are stored in an Employee[] array.
Although the array reference type is Employee, it can
hold objects of its subclasses.

Java uses dynamic method dispatch to execute the
overridden method belonging to the actual object.

The toString() method calls getRole() and calculatePay().
Therefore, each employee displays the correct role and
pay according to its actual object type.

## Conclusion

The project demonstrates compile-time polymorphism
through method overloading and run-time polymorphism
through method overriding.


# Question 4: Abstraction (Student Notification Service)

## Project Description

This project demonstrates abstraction in Java by creating
a notification service that sends messages through SMS,
Email and Push Notification channels.

## Why Notification Is an Abstract Class

Notification is an abstract class because it represents
a general notification.

It contains common properties such as recipient and
message, together with common methods such as send().

It also declares abstract methods that must be
implemented by its subclasses.

An abstract class cannot be instantiated directly.

### Compiler Error

When trying:

Notification notification = new Notification(
    "0241234567",
    "Hello student"
);

Java produces a compiler error similar to:

Notification is abstract; cannot be instantiated.

This happens because Notification is declared using
the abstract keyword. It must be extended by another
class before an object can be created.

## Why Schedulable Is an Interface

Schedulable is an interface because it defines a
behaviour that different notification classes can
implement.

It declares the schedule() method without providing
the implementation.

SmsNotification and EmailNotification implement
Schedulable because they support scheduling.

PushNotification does not implement Schedulable
because it is not required to support scheduling.

## Abstraction in the Project

The Notification class hides the implementation
details of sending different notification types.

The NotificationService works with the general
Notification type without needing to know how each
notification channel operates.

Each subclass provides its own implementation of:

- getChannel()
- isValidRecipient()
- getCost()

## Conclusion

This project demonstrates abstraction through an
abstract class and an interface.

It also demonstrates inheritance, method overriding,
polymorphism and encapsulation.