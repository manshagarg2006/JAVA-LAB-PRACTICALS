
package JAVA_LAB_PRACTICAL;

import java.util.concurrent.*;

public class Lab09_CallableFuture {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        Callable<Integer> task1 = () -> {
            int sum = 0;
            for (int i = 1; i <= 5; i++) {
                sum += i;
            }
            return sum;
        };

        Callable<Integer> task2 = () -> {
            int square = 5 * 5;
            return square;
        };

        Callable<Integer> task3 = () -> {
            int factorial = 1;
            for (int i = 1; i <= 5; i++) {
                factorial *= i;
            }
            return factorial;
        };

        try {

            Future<Integer> f1 = executor.submit(task1);
            Future<Integer> f2 = executor.submit(task2);
            Future<Integer> f3 = executor.submit(task3);

            System.out.println("Sum: " + f1.get());
            System.out.println("Square: " + f2.get());
            System.out.println("Factorial: " + f3.get());

        } catch (Exception e) {
            System.out.println(e);
        }

        executor.shutdown();

        // Scheduled Executor Service
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        Runnable scheduledTask = () ->
                System.out.println("Scheduled task executed!");

        System.out.println("Scheduling task...");

        scheduler.schedule(
                scheduledTask,
                3,
                TimeUnit.SECONDS
        );

        scheduler.shutdown();
    }
}
