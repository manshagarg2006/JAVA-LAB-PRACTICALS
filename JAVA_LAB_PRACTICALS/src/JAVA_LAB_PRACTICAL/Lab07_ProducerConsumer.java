
package JAVA_LAB_PRACTICAL;

import java.util.LinkedList;
import java.util.Queue;

// Shared bounded buffer
class BoundedBuffer {

    private Queue<Integer> buffer = new LinkedList<>();

    private final int capacity = 5;

    // Producer adds items
    public synchronized void produce(int item)
            throws InterruptedException {

        // Wait if buffer is full
        while (buffer.size() == capacity) {

            System.out.println("Buffer Full! Producer is waiting...");

            wait();
        }

        buffer.add(item);

        System.out.println("Produced: " + item);
        System.out.println("Buffer: " + buffer);

        // Notify waiting consumer
        notify();

        // Notify all waiting threads
        notifyAll();
    }

    // Consumer removes items
    public synchronized int consume()
            throws InterruptedException {

        // Wait if buffer is empty
        while (buffer.isEmpty()) {

            System.out.println("Buffer Empty! Consumer is waiting...");

            wait();
        }

        int item = buffer.remove();

        System.out.println("Consumed: " + item);
        System.out.println("Buffer: " + buffer);

        // Notify waiting producer
        notify();

        // Notify all waiting threads
        notifyAll();

        return item;
    }
}

// Producer thread
class Producer extends Thread {

    BoundedBuffer buffer;

    Producer(BoundedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {

        try {

            for (int i = 1; i <= 10; i++) {

                buffer.produce(i);

                Thread.sleep(500);
            }

        }
        catch (InterruptedException e) {

            System.out.println("Producer interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}

// Consumer thread
class Consumer extends Thread {

    BoundedBuffer buffer;

    Consumer(BoundedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {

        try {

            for (int i = 1; i <= 10; i++) {

                buffer.consume();

                Thread.sleep(1000);
            }

        }
        catch (InterruptedException e) {

            System.out.println("Consumer interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}

// Main class
public class Lab07_ProducerConsumer {

    public static void main(String[] args) {

        BoundedBuffer buffer = new BoundedBuffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.setName("Producer");
        consumer.setName("Consumer");

        System.out.println("Starting Producer and Consumer...\n");

        producer.start();
        consumer.start();

        try {

            producer.join();
            consumer.join();

        }
        catch (InterruptedException e) {

            System.out.println("Main thread interrupted!");
            Thread.currentThread().interrupt();
        }

        System.out.println("\nProducer and Consumer completed.");
    }
}
