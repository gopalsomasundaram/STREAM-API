/**
 * StreamAPI UC 2.3 - Ability to store the Transformed double value into a new List
 * * This program demonstrates how to transform primitive integers into double objects
 * and collect them into a List using the collect(Collectors.toCollection(...))
 * terminal operation.
 *
 * @author gopal
 */

import java.util.*;
import java.util.stream.Collectors;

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
            System.out.println("2. Transform to double and store in Array");
            System.out.println("3. Transform to double and store in List ");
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
                     * UC 2.2: Ability to Transform each element to double and store in Array
                     */
                    double[] convertedDouble = Arrays.stream(arr)
                            .mapToDouble(s -> (double)s)
                            .toArray();

                    System.out.println("Stream converted to Double and stored in array:");
                    Arrays.stream(convertedDouble).forEach(System.out::println);
                    break;
                case 3:
                    /*
                     * UC 2.3: Ability to store the Transformed double value into a new List
                     * 1. .mapToDouble(s->(double)s) - Transform primitive int to primitive double
                     * 2. .boxed() - Wraps primitive double into Double object (required for Collections)
                     * 3. .collect(Collectors.toCollection(ArrayList::new)) - Terminal operation to
                     * accumulate the elements into a specific List implementation.
                     */
                    List<Double> convertedList = Arrays.stream(arr)
                            .mapToDouble(s->(double)s)
                            .boxed()
                            .collect(Collectors.toCollection(ArrayList::new));

                    System.out.println("Printing Converted List: ");
                    convertedList.stream().forEach(System.out::println);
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