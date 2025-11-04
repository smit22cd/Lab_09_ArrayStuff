import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Task 1
        int[] dataPoints = new int[100];

        // Task 2
        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // Task 3
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        // Task 4
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);

        // Task 9
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));

        // Task 5
        int target = SafeInput.getRangedInt(in, "Enter an integer between 1 and 100", 1, 100);

        // Task 6
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == target) {
                count++;
            }
        }
        System.out.println("The value " + target + " was found " + count + " times in the array.");

        // Task 7
        int target2 = SafeInput.getRangedInt(in, "Enter another integer between 1 and 100", 1, 100);
        int position = -1;
        boolean found = false;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == target2) {
                position = i;
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("The value " + target2 + " was found at array index " + position);
        } else {
            System.out.println("The value " + target2 + " was not found in the array.");
        }

        // Task 8
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in the array is: " + min);
        System.out.println("The maximum value in the array is: " + max);

    }

    // Task 9
    public static double getAverage(int values[]) {
        int sum = 0;
        for (int val : values) {
            sum += val;
        }

        return (double) sum / values.length;
    }
}