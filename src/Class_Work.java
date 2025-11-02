import java.util.Random;

public class Class_Work {
    //We are practicing/learning arrays
    // The length of the array is always the indicted length minus 1
    // To keep track of the index of the array, we can use a for loop
    //It would look like this:
    //for(int i = 0; i < array.length; i++){
    //length = [i]
    //}

    // Sparse array is an array that has a lot of empty spaces to make sure that you don't have enough space.
    // To make a sparse array, we can use a for loop to set the values of the array to 0
    //We want a counter variable. We will increment each time as we add data element to the array.
    //Scaler values are passed as method parameters by copy.
    //We can use the same method to add data to the array.

    static void main() {
        Random rand = new Random();
        String[] names = {"Tom", "Jerry", "Bob", "Alice", "Jane", "Mike", "John", "Paul", "George", "Steven"};
        int[] scores = { 89, 91, 80, 97, 33, 84, 76, 45, 67, 98};

        System.out.println(names[0]);
        System.out.println(names[names.length - 1]);

        for (int i = 0; i < names.length; i++) {
            System.out.printf("%-8s\t%3d\n", names[i], scores[i]);
        }

        int[] data = new int[100]; // Creates an array of length 100 ints index 0-99

        for (int i = 0; i < data.length; i++) { // this is called a traversal to show all values in the array.
            data[i] = rand.nextInt(100) + 1;
            System.out.printf("%-4d\t", data[i]);
        }

        //Sum and Average
        int sum = 0;
        double average = 0.0;

        for (int i = 0; i < data.length; i++) {
            sum = sum + data[i]; // sum += data[i];
        }

        System.out.println();

        average = (double)sum / data.length; // the (double) casts the sum to a double.

        System.out.printf("%-6d\t%5.2f", (double)sum / data.length);


    }
}
