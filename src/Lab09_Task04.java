import java.util.Random;
public class Lab09_Task04 {
    public static void main(String[] args) {
        //I need to make an array that caluate the sum of all points and the average of all points.
        int[] dataPoints;
        Random rand = new Random();
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }
        int sum = 0;
        double average = 0.0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
        }
        average = (double)sum / dataPoints.length;

        System.out.println("the sum of all points is " + sum);
        System.out.println("the average of all points is " + average);
    }
}
