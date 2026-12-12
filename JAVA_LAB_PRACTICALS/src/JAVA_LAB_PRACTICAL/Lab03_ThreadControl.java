
package JAVA_LAB_PRACTICAL;

// Thread 1: Prints numbers
class NumberThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Number Thread: " + i);

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println("Number Thread interrupted!");
                break;
            }
        }

        System.out.println("Number Thread completed.");
    }
}

// Thread 2: Prints alphabets
class AlphabetThread extends Thread {

    public void run() {

        for (char ch = 'A'; ch <= 'E'; ch++) {

            System.out.println("Alphabet Thread: " + ch);

            try {
                Thread.sleep(700);
            }
            catch (InterruptedException e) {
                System.out.println("Alphabet Thread interrupted!");
                break;
            }
        }

        System.out.println("Alphabet Thread completed.");
    }
}

// Thread 3: Demonstrates interrupt()
class MessageThread extends Thread {

    public void run() {

        try {

            for (int i = 1; i <= 10; i++) {

                System.out.println("Message Thread running: " + i);

                Thread.sleep(1000);
            }

        }
        catch (InterruptedException e) {

            System.out.println(
                "Message Thread was interrupted while sleeping!"
            );
        }

        System.out.println("Message Thread completed.");
    }
}

// Main class
public class Lab03_ThreadControl {

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        AlphabetThread t2 = new AlphabetThread();
        MessageThread t3 = new MessageThread();

        t1.setName("Number-Thread");
        t2.setName("Alphabet-Thread");
        t3.setName("Message-Thread");

        // Starting all three threads
        System.out.println("Starting all threads...\n");

        t1.start();
        t2.start();
        t3.start();

        try {

            // Main thread waits for 1.5 seconds
            Thread.sleep(1500);

            // Interrupting the third thread
            System.out.println("\nInterrupting Message Thread...\n");

            t3.interrupt();

            // Main thread waits for first thread
            t1.join();

            System.out.println("\nNumber Thread has finished.");

            // Main thread waits for second thread
            t2.join();

            System.out.println("Alphabet Thread has finished.");

            // Wait for third thread
            t3.join();

        }
        catch (InterruptedException e) {

            System.out.println("Main thread interrupted!");
        }

        System.out.println("\nAll threads have completed.");
    }
}
