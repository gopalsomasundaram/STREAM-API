/**
 * StreamAPI UC 2.2 - Ability to Transform Elements and Store Results
 * * This program demonstrates the transformation capabilities of the Stream API.
 * It converts an integer array into a stream, maps each element to a double
 * type, and collects the transformed elements back into a new array.
 *
 * @author gopal
 */

import java.util.Arrays;
import java.util.Scanner;

public class StreamAPI {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // Input: Array size and elements
        System.out.println("Enter the size of the int array you would like to enter:");
        int n = scanner.nextInt();

        System.out.println("Enter the elements:");
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = scanner.nextInt();
        }

        // Flag to control the menu loop execution
        boolean stop = false;

        // Menu-driven loop for Stream operations
        while(true){
            if(stop) break;
            System.out.println("\n--- Stream API Menu ---");
            System.out.println("1. Iterate and show elements of stream ");
            System.out.println("2. Transform to double and store");
            System.out.println("Any other number to Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch(choice){
                case 1:
                    /*
                     * UC 2.1: Basic iteration
                     * 1. Arrays.stream(arr) - Source
                     * 2. .forEach() - Terminal operation
                     */
                    System.out.println("Iterating through stream elements:");
                    Arrays.stream(arr).forEach(System.out::println);
                    break;
                case 2:
                    /*
                     * UC 2.2: Ability to Transform each element to double and store result
                     * 1. Arrays.stream(arr) - Source (IntStream)
                     * 2. .mapToDouble(s -> (double)s) - Intermediate transformation function
                     * 3. .toArray() - Terminal operation to store the result in a new double array
                     */
                    double[] convertedDouble = Arrays.stream(arr)
                            .mapToDouble(s -> (double)s)
                            .toArray();

                    System.out.println("Stream converted to Double and stored in array:");
                    Arrays.stream(convertedDouble).forEach(System.out::println);
                    break;
                default:
                    System.out.println("Exiting program...");
                    stop = true;
                    break;
            }
        }
        // Properly closing resources
        scanner.close();
    }
}