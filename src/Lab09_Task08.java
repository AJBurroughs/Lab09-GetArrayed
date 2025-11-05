import java.util.Random;

public class Lab09_Task08 {
    public static void main(String[] args) {

        int min = 100;
        int max = 0;
        Random rand = new Random();
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1;
            dataPoints[i] = rand.nextInt(100) + 1;
            System.out.printf("|\t%-1d\t|\n", dataPoints[i]);
            // I need to sort and find the lowest and highest number in the array.
            if( dataPoints[i] < min ) {
                min = dataPoints[i];

            }
            if(i > 0 && dataPoints[i] > max) {
                max = dataPoints[i];
            }

    }
        System.out.println("The highest number is " + max);
        System.out.println("The lowest number is " + min);
}}
