import java.util.Random;
import java.util.Scanner;

public class Lab09_Task07 {
    public static void main(String[] args) {

        int choice = SafeInput.getRangedInt(new Scanner(System.in), "Enter a number between 1 and 100", 1, 100);
        Random rand = new Random();
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1;
            dataPoints[i] = rand.nextInt(100) + 1;
            //I need to write a for loop that will find the number the user inputted and print the index of that number.
            if (choice == dataPoints[i]) {
                System.out.printf("|\t%-1d\t|\n", dataPoints[i]);
                System.out.println("The number " + choice + " is at position " + i);
                break;
        }
            else {
                System.out.println("The number " + choice + " is not in the array");
            }

        }
    }
}
