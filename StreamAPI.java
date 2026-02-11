/**
 * StreamAPI UC 2.9 - Ability to Sort Stream in Ascending Order
 * This program demonstrates the sorting capabilities of the Stream API.
 * It utilizes the stateful intermediate operation sorted() to arrange
 * elements in their natural order before displaying them.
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
            System.out.println("6. Find Min and Max even numbers");
            System.out.println("7. Find the sum and the average");
            System.out.println("8. Find if all or any are even");
            System.out.println("9. Sort stream in ascending order");
            System.out.println("Any other number to Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch(choice){
                case 1:
                    /* UC 2.1: Basic iteration */
                    System.out.println("Iterating through stream elements:");
                    Arrays.stream(arr).forEach(System.out::println);
                    break;
                case 2:
                    /* UC 2.2: Transform to double and store in Array */
                    double[] convertedDouble = Arrays.stream(arr)
                            .mapToDouble(s -> (double)s)
                            .toArray();
                    System.out.println("Stream converted to Double and stored in array:");
                    Arrays.stream(convertedDouble).forEach(System.out::println);
                    break;
                case 3:
                    /* UC 2.3: Transform to double and store in List */
                    List<Double> convertedList = Arrays.stream(arr)
                            .mapToDouble(s->(double)s)
                            .boxed()
                            .collect(Collectors.toCollection(ArrayList::new));
                    System.out.println("Printing Converted List: ");
                    convertedList.stream().forEach(System.out::println);
                    break;
                case 4:
                    /* UC 2.4: Filter even numbers */
                    int[] evenElements = Arrays.stream(arr)
                            .filter(num -> (num % 2) == 0)
                            .toArray();
                    System.out.println("Elements of array that are even:");
                    Arrays.stream(evenElements).forEach(System.out::println);
                    break;
                case 5:
                    /* UC 2.5: Find first even number */
                    int firstEven = Arrays.stream(arr)
                            .filter(x -> x % 2 == 0)
                            .findFirst().orElse(-1);
                    if(firstEven == -1) {
                        System.out.println("No Even Numbers in array");
                    } else {
                        System.out.println("The first even number is: " + firstEven);
                    }
                    break;
                case 6:
                    /* UC 2.6: Find min and max even numbers */
                    OptionalInt minEven = Arrays.stream(arr).filter(x -> x % 2 == 0).min();
                    OptionalInt maxEven = Arrays.stream(arr).filter(x -> x % 2 == 0).max();
                    if (minEven.isPresent() && maxEven.isPresent()) {
                        System.out.println("Minimum even number: " + minEven.getAsInt());
                        System.out.println("Maximum even number: " + maxEven.getAsInt());
                    } else {
                        System.out.println("No even numbers found to determine min/max.");
                    }
                    break;
                case 7:
                    /* UC 2.7: Find sum and average */
                    int totalSum = Arrays.stream(arr).sum();
                    OptionalDouble avgValue = Arrays.stream(arr).average();
                    System.out.println("Sum of elements: " + totalSum);
                    if (avgValue.isPresent()) {
                        System.out.printf("Average of elements: %.2f%n", avgValue.getAsDouble());
                    } else {
                        System.out.println("Average: N/A (Empty Stream)");
                    }
                    break;
                case 8:
                    /* UC 2.8: Find if all or any match condition */
                    boolean allEven = Arrays.stream(arr).allMatch(num -> num % 2 == 0);
                    boolean anyEven = Arrays.stream(arr).anyMatch(num -> num % 2 == 0);
                    System.out.println("Are all numbers even? " + (allEven ? "Yes" : "No"));
                    System.out.println("Is there at least one even number? " + (anyEven ? "Yes" : "No"));
                    break;
                case 9:
                    /*
                     * UC 2.9: Ability to sort the stream in ascending order
                     * 1. Arrays.stream(arr) - Source
                     * 2. .sorted() - Stateful intermediate operation. It buffers all
                     * elements to perform the sort before passing them to the next stage.
                     * 3. .forEach() - Displays sorted elements horizontally.
                     */
                    System.out.println("Elements sorted in ascending order:");
                    Arrays.stream(arr)
                            .sorted()
                            .forEach(System.out::println);
                    System.out.println();
                    break;
                default:
                    System.out.println("Exiting program...");
                    stop = true;
                    break;
            }
        }
        scanner.close();
    }
}