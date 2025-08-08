public class lagestarry{
    public static void main(String[] args) {
        // Declare and initialize the array with predefined values
        int[] numbers = {10, 25, 30, 5, 40};

        // Find the maximum element using traditional for loop
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        // Display the array elements
        System.out.println("Array elements are:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Display the maximum element
        System.out.println("\nMaximum element: "+max);
}
}