// Noah TerBest

import java.util.Scanner;

public class main {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int count = 0;
        double sum = 0.0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;

        while (count < 5) {
            System.out.print("Enter floating-point value " + (count + 1) + ": ");
            double value = input.nextDouble();

            sum += value;

            if (value > max) {
                max = value;
            }

            if (value < min) {
                min = value;
            }

            count++;
        }

        double average = sum / 5;
        double interest = sum * 0.20;

        System.out.println("\nResults:");
        System.out.printf("Total: %.2f\n", sum);
        System.out.printf("Average: %.2f\n", average);
        System.out.printf("Maximum: %.2f\n", max);
        System.out.printf("Minimum: %.2f\n", min);
        System.out.printf("Interest on total at 20%%: %.2f\n", interest);

        input.close();

    }

}
