Q23. Handle ArithmeticException, NumberFormatException and ArrayIndexOutOfBoundsException

Logic:
Read the two numbers as text so invalid numeric input can raise NumberFormatException. Then perform division and access the selected array index.

Eclipse note:
 To test the other catches, enter abc as a number (NumberFormatException), or use index 8 (ArrayIndexOutOfBoundsException). Each run demonstrates one exception.

Main source file: MultipleExceptionDemo.java

Sample output:
Enter first number: 20
Enter second number: 0
Error: Cannot divide by zero.
Program completed.
