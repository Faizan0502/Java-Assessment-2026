class Bank {
    private int balance = 1000;
    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited " + amount + ", Balance = " + balance);
    }
    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew " + amount + ", Balance = " + balance);
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " - Insufficient balance. Balance = " + balance);
        }
    }
    int getBalance() {
        return balance;
    }
    public static void main(String[] args) throws InterruptedException {
        Bank account = new Bank();
        Thread t1 = new Thread(() -> account.deposit(500), "DepositThread");
        Thread t2 = new Thread(() -> account.withdraw(300), "WithdrawThread");
        Thread t3 = new Thread(() -> account.withdraw(200), "WithdrawThread2");
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Final Balance = " + account.getBalance());
    }
}
