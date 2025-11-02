import java.util.Random;
public class Lab09_Task02 {
    static void main(String[] args) {
        int[] dataPoints;
        Random rand = new Random();
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
            System.out.printf("%-1d\t", dataPoints[i]);


        }
    }
}
