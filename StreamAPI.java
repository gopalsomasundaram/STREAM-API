/**
 * StreamAPI UC 2.1 - Ability to Create a Stream and Iterate
 * This program demonstrates the basics of the Java Stream API by
 * converting a primitive integer array into a stream and processing
 * its elements using a terminal operation.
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
        //bool for stopping loop
        boolean stop = false;
        //forever menu loop
        while(true){
            if(stop) break;

            System.out.println("\n--- Stream API Menu ---");
            System.out.println("1. Iterate and show elements of stream (UC 2.1)");
            System.out.println("Any other number to Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch(choice){
                case 1:
                    /*
                     * 1. Arrays.stream(arr) - Converts the primitive array into an IntStream (Source)
                     * 2. .forEach() - A terminal operation that consumes the stream (Action)
                     * 3. System.out::println - Method reference to print each element
                     */
                    System.out.println("Iterating through stream elements:");
                    Arrays.stream(arr).forEach(System.out::println);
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