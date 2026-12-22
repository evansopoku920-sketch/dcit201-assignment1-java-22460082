\# Question 4: Abstraction (Student Notification Service)



\## Introduction



This project demonstrates abstraction in Java using

a student notification service.



The system sends notifications through SMS, Email

and Push Notification channels.



\## Why Notification Is an Abstract Class



Notification is an abstract class because it provides

the common properties and methods shared by all

notification types.



It contains recipient and message fields, getters

and abstract methods that subclasses must implement.



It cannot be used to create objects directly.



\## Why Schedulable Is an Interface



Schedulable is an interface because it defines a

behaviour that different notification classes can

implement.



SMS and Email notifications implement Schedulable,

while PushNotification does not.



\## Testing the Abstract Class



I tried creating an object directly from Notification

using:



Notification n = new Notification("0241234567", "Hello");



The compiler produced an error similar to:



Notification is abstract; cannot be instantiated.



This happens because Java does not allow objects

to be created directly from abstract classes.



\## Conclusion



Abstraction hides unnecessary implementation details

and allows users to work with a general notification

class without knowing how each notification channel

works internally.

