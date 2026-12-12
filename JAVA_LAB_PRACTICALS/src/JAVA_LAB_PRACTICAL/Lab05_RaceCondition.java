
package JAVA_LAB_PRACTICAL;

// Shared counter without synchronization
class UnsafeCounter {

    int count = 0;

    void increment() {
        count++;
    }
}

// Shared counter with synchronization
class SafeCounter {

    int count = 0;

    synchronized void increment() {
        count++;
    }
}

// Thread task
class CounterTask extends Thread {

    UnsafeCounter unsafeCounter;
    SafeCounter safeCounter;
    boolean useSynchronization;

    CounterTask(UnsafeCounter counter, boolean useSynchronization) {
        this.unsafeCounter = counter;
        this.useSynchronization = useSynchronization;
    }

    CounterTask(SafeCounter counter) {
        this.safeCounter = counter;
        this.useSynchronization = true;
    }

    public void run() {

        for (int i = 1; i <= 100000; i++) {

            if (useSynchronization) {
                safeCounter.increment();
            } else {
                unsafeCounter.increment();
            }
        }
    }
}

public class Lab05_RaceCondition {

    public static void main(String[] args) {

        System.out.println("===== WITHOUT SYNCHRONIZATION =====");

        UnsafeCounter unsafe = new UnsafeCounter();

        CounterTask t1 = new CounterTask(unsafe, false);
        CounterTask t2 = new CounterTask(unsafe, false);
        CounterTask t3 = new CounterTask(unsafe, false);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Expected Count: 300000");
        System.out.println("Actual Count: " + unsafe.count);

        System.out.println("\n===== WITH SYNCHRONIZATION =====");

        SafeCounter safe = new SafeCounter();

        CounterTask t4 = new CounterTask(safe);
        CounterTask t5 = new CounterTask(safe);
        CounterTask t6 = new CounterTask(safe);

        t4.start();
        t5.start();
        t6.start();

        try {
            t4.join();
            t5.join();
            t6.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Expected Count: 300000");
        System.out.println("Actual Count: " + safe.count);

        System.out.println("\nProgram completed.");
    }
}
