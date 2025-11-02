public class Lab09_Task03 {
    public static void main(String[] args) {
        int[] dataPoints;
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1;
        }
        for (int i = 0; i < dataPoints.length; i++) {
            //I need to print the data with a space, then vertical bar and then a space
            System.out.printf("%-1d\t|\t", dataPoints[i]); // \t means that the code will print a tab
        }
    }
}
