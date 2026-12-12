
package JAVA_LAB_PRACTICAL;

public class Lab04_ThreadLifecycle {

    // Shared variables for controlling thread execution
    static volatile boolean allowSleep = false;
    static volatile boolean keepRunning = true;

    static Object lock = new Object();

    // Thread to demonstrate different states
    static class StateDemoThread extends Thread {

        public void run() {

            System.out.println("State Demo Thread started.");

            // RUNNABLE state: busy waiting
            while (!allowSleep) {
                Thread.yield();
            }

            try {

                // TIMED_WAITING state
                System.out.println("Thread is going to sleep...");
                Thread.sleep(1500);

                // WAITING state
                synchronized (lock) {

                    System.out.println("Thread is waiting for notification...");

                    lock.wait();
                }

            }
            catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
            }

            System.out.println("State Demo Thread completed.");
        }
    }

    // Daemon thread
    static class DaemonDemoThread extends Thread {

        public void run() {

            while (keepRunning) {

                System.out.println("Daemon Thread is running...");

                try {
                    Thread.sleep(500);
                }
                catch (InterruptedException e) {
                    break;
                }
            }

            System.out.println("Daemon Thread stopped.");
        }
    }

    // Method to wait until a particular state is reached
    static void waitForState(Thread t, Thread.State state) {

        long endTime = System.currentTimeMillis() + 3000;

        while (t.getState() != state &&
                System.currentTimeMillis() < endTime) {

            Thread.yield();
        }

        System.out.println("Current State: " + t.getState());
    }

    public static void main(String[] args) {

        StateDemoThread t1 = new StateDemoThread();

        // NEW state
        System.out.println("1. New State: " + t1.getState());

        // Starting thread
        t1.start();

        // RUNNABLE state
        waitForState(t1, Thread.State.RUNNABLE);

        // Allow thread to proceed to sleep
        allowSleep = true;

        // TIMED_WAITING state
        waitForState(t1, Thread.State.TIMED_WAITING);

        // WAITING state
        waitForState(t1, Thread.State.WAITING);

        // Notify waiting thread
        synchronized (lock) {
            lock.notify();
        }

        try {
            // Wait for thread completion
            t1.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        // TERMINATED state
        System.out.println("Final State: " + t1.getState());

        System.out.println("\n===== DAEMON THREAD =====");

        DaemonDemoThread daemon = new DaemonDemoThread();

        // Setting daemon before starting
        daemon.setDaemon(true);

        // Setting thread priority
        daemon.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Is Daemon: " + daemon.isDaemon());
        System.out.println("Priority: " + daemon.getPriority());

        daemon.start();

        try {
            Thread.sleep(1500);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        keepRunning = false;

        try {
            daemon.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nMain thread completed.");
    }
}
