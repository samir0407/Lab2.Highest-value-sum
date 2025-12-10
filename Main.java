package Lab2FileSum;

import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double sum = 0;
        double max = Double.MIN_VALUE;

        try {
            Scanner scanner = new Scanner(new File("Input.txt"));
            scanner.useDelimiter(",");

            while (scanner.hasNext()) {
                String token = scanner.next().trim();
                if (!token.isEmpty()) {
                    double value = Double.parseDouble(token);
                    sum += value;
                    if (value > max) {
                        max = value;
                    }
                }
            }
            scanner.close();

            PrintWriter writer = new PrintWriter("Output.txt");
            writer.println("Sum: " + sum);
            writer.println("Highest Value: " + max);
            writer.close();

            System.out.println("Output written to Output.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}