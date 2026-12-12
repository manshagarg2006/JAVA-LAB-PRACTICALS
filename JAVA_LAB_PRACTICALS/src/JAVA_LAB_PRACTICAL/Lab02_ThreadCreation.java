
package JAVA_LAB_PRACTICAL;

// Thread created by extending Thread class
class MyThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                "Thread Class: " + i +
                " | Thread Name: " + Thread.currentThread().getName()
            );

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Thread created by implementing Runnable interface
class MyRunnable implements Runnable {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                "Runnable Interface: " + i +
                " | Thread Name: " + Thread.currentThread().getName()
            );

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Main class
public class Lab02_ThreadCreation {

    public static void main(String[] args) {

        // Creating thread using Thread class
        MyThread t1 = new MyThread();

        // Creating thread using Runnable interface
        MyRunnable obj = new MyRunnable();
        Thread t2 = new Thread(obj);

        // Setting thread names
        t1.setName("Thread-1");
        t2.setName("Thread-2");

        // Starting both threads
        t1.start();
        t2.start();

        System.out.println("Main thread: "
                + Thread.currentThread().getName());
    }
}
