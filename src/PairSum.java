void main() {

    Scanner scanner;
    scanner = new Scanner(System.in);

    IO.println("Enter the number of elements: ");
    int n = scanner.nextInt();

    while (n <= 0) {
        IO.println("Array size must be larger than 0. Please try again.");
        n = scanner.nextInt();
    }

    int[] array = new int[n];

    IO.println("Enter " + n + "integer values one at a time.");
    for (int i = 0; i < n; i++) {
        IO.println("Element [" + i + "]: ");
        array[i] = scanner.nextInt();
    }

    IO.println("Enter the Target Sum: ");
    int Target = scanner.nextInt();

    boolean found = false;

    for (int i = 0; i < array.length && !found; i++) {
        for (int j = i + 1; j < array.length; j++) {
            if (array[i] + array[j] == Target) {

                IO.println("\nPair Found");
                IO.println("Arrays: " + i + " and " + j);
                IO.println("Values: " + array[i] + " and " + array[j]);
                IO.println("Equation: " + array[i] + " + " + array[j] + " = " + Target);
                found = true;

            }
        }
    }

    if (!found) {
        IO.println("\nNo pair with the target sum " + Target + " found ");
    }

    scanner.close();

}