/**
 * StreamAPI UC 2.5 - Ability to Peek and Show the First Even Number
 * This program demonstrates how to use the findFirst() terminal operation
 * to retrieve the initial element that matches a specific predicate,
 * showcasing short-circuiting behavior in a Stream pipeline.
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
            System.out.println("4. Filter for even elements in Array");
            System.out.println("5. Find First even element in Array");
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
                     */
                    List<Double> convertedList = Arrays.stream(arr)
                            .mapToDouble(s->(double)s)
                            .boxed()
                            .collect(Collectors.toCollection(ArrayList::new));

                    System.out.println("Printing Converted List: ");
                    convertedList.stream().forEach(System.out::println);
                    break;
                case 4:
                    /*
                     * UC 2.4: Ability to filter the even numbers
                     */
                    int[] evenElements = Arrays.stream(arr)
                            .filter(num -> (num % 2) == 0)
                            .toArray();

                    System.out.println("Elements of array that are even:");
                    Arrays.stream(evenElements)
                            .forEach(System.out::println);
                    break;
                case 5:
                    /*
                     * UC 2.5: Ability to peek and show the first even number
                     * 1. .filter(x -> x % 2 == 0) - Identifies candidates
                     * 2. .findFirst() - Terminal operation that returns an OptionalInt
                     * containing the first matching element.
                     * 3. .orElse(-1) - Handles the case where no even number exists
                     * by providing a default value.
                     */
                    int firstEven = Arrays.stream(arr)
                            .filter(x -> x % 2 == 0)
                            .findFirst().orElse(-1);

                    if(firstEven == -1) {
                        System.out.println("No Even Numbers in array");
                    } else {
                        System.out.println("The first even number is: " + firstEven);
                    }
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