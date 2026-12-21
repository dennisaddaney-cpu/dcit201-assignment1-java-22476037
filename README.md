# dcit201-assignment1-java-22476037
Object-Oriented Programming Principles in Java















































































# QUESTION 2: INHERITANCE (TRANSPORT FARES)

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
