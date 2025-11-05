import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Random;
import java.util.Scanner;

public class Lab09_Task05 {
    public static void main(String[] args) {
        int appear = 0;
        int choice = SafeInput.getRangedInt(new Scanner(System.in), "Enter a number between 1 and 100", 1, 100);

        Random rand = new Random();
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
            System.out.printf("|\t%-1d\t|\n", dataPoints[i]);
            if (choice == dataPoints[i]) {
                appear = appear + 1;
            }
            else {
            }
        }
        System.out.println();
        System.out.println("The number appears " + appear + " times in the array");
    }
}
