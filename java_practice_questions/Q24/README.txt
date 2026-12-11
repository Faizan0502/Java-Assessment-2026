Q24. Login validation using custom InvalidLoginException

Logic:
Create a custom exception. The validateLogin() method declares throws and uses throw when credentials are incorrect.

Eclipse note:
 For testing an invalid attempt, enter any username or password other than admin / 12345. This is a classroom example, not production authentication.

Main source file: InvalidLoginException.java

Sample output:
Enter username: admin
Enter password: 12345
Login successful.
