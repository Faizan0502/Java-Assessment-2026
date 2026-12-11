Q19. Bank – concurrent deposit and withdrawal using threads and synchronization

Logic:
synchronized methods ensure that only one thread updates the shared balance at a time.

Eclipse note:
 Thread execution order can vary between runs. The final balance remains consistent because deposit() and withdraw() are synchronized.

Main source file: Bank.java

Sample output:
DepositThread deposited 500, Balance = 1500
WithdrawThread withdrew 300, Balance = 1200
WithdrawThread2 withdrew 200, Balance = 1000
Final Balance = 1000
