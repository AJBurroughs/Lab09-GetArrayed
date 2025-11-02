public class Lab09_Task01 {
    public static void main(String[] args) {
        int[] dataPoints;
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1;
        }
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("%-1d\t", dataPoints[i]);
        }
    }
}
