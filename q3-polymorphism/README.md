\# Question 3: Polymorphism – Staff Payroll System



\## 1. Introduction



This project implements a Staff Payroll System using object-oriented programming concepts in Java. It manages four categories of employees: salaried staff, hourly employees, commission employees and interns.



\## 2. Compile-Time Polymorphism



Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.



The `calculateBonus()` method has two versions:



\- `calculateBonus(Employee e)` calculates a default bonus of 10%.

\- `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage supplied as an argument.



Java determines which method to execute based on the number and types of arguments passed.



\## 3. Run-Time Polymorphism



Run-time polymorphism is demonstrated through method overriding.



The `HourlyEmployee`, `CommissionEmployee` and `Intern` classes inherit from the `Employee` class and provide their own implementations of `getRole()` or `calculatePay()` where required.



The `totalPayroll()` method accepts an `Employee\[]` array and calls `calculatePay()` for each employee. Java executes the correct overridden method based on the actual object type at run time.



\## 4. Why Each Employee Displays the Correct Role



All employees are stored in an array of type `Employee\[]`. However, each array element refers to an actual employee object.



When `toString()` calls `getRole()` and `calculatePay()`, Java uses dynamic method dispatch to execute the appropriate overridden methods belonging to the actual object.



Therefore, hourly employees display "Hourly", commission employees display "Commission", interns display "Intern", and ordinary employees display "Salaried".



\## 5. Testing



The `PayrollTest` class creates one employee of each type and stores them in a single `Employee\[]` array.



It tests:



\- Displaying employee information.

\- Calculating total payroll.

\- Calculating bonuses using both overloaded methods.

\- Describing each employee using pattern matching with `instanceof`.



\## 6. Conclusion



The project demonstrates encapsulation, inheritance, method overriding, method overloading and run-time polymorphism in Java.



