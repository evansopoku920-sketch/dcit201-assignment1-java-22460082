# Question 2: Inheritance (Transport Fares)

## Class Hierarchy

Vehicle
|
|---- Trotro
|
|---- Taxi
|
|---- IntercityBus
       |
       |---- VipBus

## Explanation

Vehicle is the parent class. It contains the common
properties and methods shared by all vehicles.

Trotro inherits from Vehicle and calculates fares
using GHS 0.80 per kilometre.

Taxi inherits from Vehicle and has a fixed capacity
of 4 passengers. Air-conditioned taxis charge 20%
more than the normal fare.

IntercityBus inherits from Vehicle and adds a company
name.

VipBus inherits from IntercityBus and charges 1.5
times the normal intercity bus fare. It also has
a Wi-Fi feature.

## Why getRegistrationNumber() Cannot Be Overridden

The getRegistrationNumber() method in Vehicle is
declared final.

Java does not allow a final method to be overridden
in a subclass.

If we try to override it in Taxi, the compiler
produces an error similar to:

"getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle.
Overridden method is final."

## Conclusion

Inheritance allows subclasses to reuse the properties
and methods of a parent class. It reduces code
duplication and makes the program easier to maintain.