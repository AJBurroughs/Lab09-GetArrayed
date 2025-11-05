import java.util.Random;

public class Task09_Lab09 {
    public static void main(String[] args) {
        int value = (int) getAverege(50);
    }

    public static double getAverege(int pipe){

        int[] dataPoints;
        Random rand = new Random();
        dataPoints = new int[pipe];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;

        }

        int sum = 0;
        double average = 0.0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
        }
        average = (double)sum / dataPoints.length;

        System.out.println("the average of all points is " + average);

        return average;
    }
}
