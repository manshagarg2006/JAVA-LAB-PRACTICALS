
package JAVA_LAB_PRACTICAL;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

// Generic class
class DataHolder<T> {

    private T data;

    DataHolder(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void display() {
        System.out.println("Stored Data: " + data);
    }
}

public class Lab20_GenericsFileHandling {

    public static void main(String[] args) {

        // 1. Generics with Integer
        DataHolder<Integer> intData = new DataHolder<>(100);
        intData.display();

        // 2. Generics with String
        DataHolder<String> stringData =
                new DataHolder<>("Hello Java");

        stringData.display();

        // 3. Generics with Double
        DataHolder<Double> doubleData =
                new DataHolder<>(95.5);

        doubleData.display();

        // 4. File Handling - Writing to a file
        try {
            FileWriter writer =
                    new FileWriter("student.txt");

            writer.write("Student Name: Mansha\n");
            writer.write("Course: CSE AI ML\n");
            writer.write("Marks: 95.5\n");

            writer.close();

            System.out.println("\nData written successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: "
                    + e.getMessage());
        }

        // 5. File Handling - Reading from a file
        try {
            FileReader reader =
                    new FileReader("student.txt");

            BufferedReader br =
                    new BufferedReader(reader);

            String line;

            System.out.println("\nReading File Contents:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: "
                    + e.getMessage());
        }
    }
}
