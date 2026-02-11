/**
 * StreamAPI UC 2.4 - Ability to Filter Even Numbers and Store Results
 * This program demonstrates the filtering capabilities of the Stream API.
 * It uses a predicate to identify even numbers within an IntStream and
 * collects the filtered results into a new array.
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
                     * UC 2.4: Ability to filter the even numbers from the number Stream and store result
                     * 1. Arrays.stream(arr) - Source (IntStream)
                     * 2. .filter(num -> (num % 2) == 0) - Intermediate operation using a Predicate
                     * to allow only even numbers to pass through.
                     * 3. .toArray() - Terminal operation to collect results into an int array.
                     */
                    int[] evenElements = Arrays.stream(arr)
                            .filter(num -> (num % 2) == 0)
                            .toArray();

                    System.out.println("Elements of array that are even:");
                    Arrays.stream(evenElements)
                            .forEach(System.out::println);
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