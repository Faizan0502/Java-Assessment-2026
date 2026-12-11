Q22. Employee Payroll System using interfaces and runtime polymorphism

Logic:
Each employee class implements Payroll differently. A Payroll reference can refer to any implementation.

Eclipse note:
 Tax rates and salary rules are sample assumptions for demonstrating interface implementation and runtime polymorphism; the journal does not specify rates.

Main source file: Payroll.java

Sample output:
Permanent Employee
Gross Salary = 50000.0
Tax = 5000.0
Net Salary = 45000.0

Contract Employee
Gross Salary = 30000.0
Tax = 1500.0
Net Salary = 28500.0

Part-Time Employee
Gross Salary = 16000.0
Tax = 320.0
Net Salary = 15680.0
