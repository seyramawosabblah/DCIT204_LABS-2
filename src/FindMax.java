import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements: ");
        int n = scanner.nextInt();

        while (n<=0) {
            System.out.println("Array size must be larger than 0. Please try again.");
            n = scanner.nextInt();
        }

        //CREATING THE ARRAY
        int[] array = new int[n];

        System.out.println("Enter " + n + " integer values one at a time.");
        for (int i=0; i < n; i++) {
            System.out.println("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        System.out.println("\n----- Results -----");
        System.out.println("Maximum value  : " + maxValue);
        System.out.println("Found at index : " + maxIndex);
        System.out.println("--------------------");

        scanner.close();
    }
}
