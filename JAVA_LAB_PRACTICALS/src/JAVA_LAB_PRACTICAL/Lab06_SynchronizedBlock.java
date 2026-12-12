
package JAVA_LAB_PRACTICAL;

// Common interface for bank operations
interface BankOperations {
    void deposit(int amount);
    void withdraw(int amount);
    int getBalance();
}

// Implementation using synchronized blocks
class BlockBankAccount implements BankOperations {

    private int balance = 1000;

    public void deposit(int amount) {

        System.out.println("Deposit operation started.");

        // Only critical section is synchronized
        synchronized (this) {
            balance = balance + amount;
        }

        System.out.println("Deposit operation completed.");
    }

    public void withdraw(int amount) {

        System.out.println("Withdraw operation started.");

        // Only critical section is synchronized
        synchronized (this) {
            balance = balance - amount;
        }

        System.out.println("Withdraw operation completed.");
    }

    public int getBalance() {
        return balance;
    }
}

// Implementation using synchronized methods
class MethodBankAccount implements BankOperations {

    private int balance = 1000;

    public synchronized void deposit(int amount) {

        balance = balance + amount;
    }

    public synchronized void withdraw(int amount) {

        balance = balance - amount;
    }

    public int getBalance() {
        return balance;
    }
}

// Thread for depositing money
class DepositTask extends Thread {

    BankOperations account;

    DepositTask(BankOperations account) {
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 100000; i++) {
            account.deposit(10);
        }
    }
}

// Thread for withdrawing money
class WithdrawTask extends Thread {

    BankOperations account;

    WithdrawTask(BankOperations account) {
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 100000; i++) {
            account.withdraw(10);
        }
    }
}

// Main class
public class Lab06_SynchronizedBlock {

    public static void main(String[] args) {

        System.out.println("===== SYNCHRONIZED BLOCK =====");

        BlockBankAccount account1 = new BlockBankAccount();

        DepositTask t1 = new DepositTask(account1);
        WithdrawTask t2 = new WithdrawTask(account1);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Balance: "
                + account1.getBalance());

        System.out.println("\n===== SYNCHRONIZED METHOD =====");

        MethodBankAccount account2 = new MethodBankAccount();

        DepositTask t3 = new DepositTask(account2);
        WithdrawTask t4 = new WithdrawTask(account2);

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Balance: "
                + account2.getBalance());

        System.out.println("\nProgram completed.");
    }
}
