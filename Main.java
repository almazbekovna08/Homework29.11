// Task 11. Sum of numbers at odd indices
//public class Main {
//    public static void main(String[] args) {
//        int[] arr = {2, 4, 6, 8, 1, 3, 5, 7};
//        int sum = 0;
//
//        System.out.print("Array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//
//        for (int i = 1; i < arr.length; i += 2) {
//            sum += arr[i];
//        }
//
//        System.out.println("Sum of values at indices 1, 3, 5, and 7: " + sum);
//    }
//}
//// Task 12. Count multiples of 3
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] arr = new int[10];
//        int count = 0;
//
//        System.out.println("Enter 10 integers:");
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = scanner.nextInt();
//            if (arr[i] % 3 == 0) {
//                count++;
//            }
//        }
//
//        System.out.println("Count of values divisible by 3 (including zero). : " + count);
//        scanner.close();
//    }
//}

// Task 13. Find the first matching value
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] arr = {5, 2, 8, 2, 7, 9, 1, 4};
//
//        System.out.print("Enter number, that you want to find: ");
//        int target = scanner.nextInt();
//
//        int foundIndex = -1; // because index -1 doesn't exist
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == target) {
//                foundIndex = i;
//                break;
//            }
//        }
//
//        if (foundIndex != -1) {
//            System.out.println("Index: " + foundIndex);
//        } else {
//            System.out.println("Not found");
//        }
//    }
//}
// Task 14. Replace values above a limit
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] arr = {4, 12, 7, 20, 3, 15, 8};
//
//        System.out.print("Limit: ");
//        int limit = scanner.nextInt();
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > limit) {
//                arr[i] = limit;
//            }
//        }
//
//        for (int j = 0; j < arr.length; j++ ) {
//            System.out.print(arr[j] + " ");
//        }
//    }
//}
// Task 15. Calculate a shopping total
//public class Main {
//    public static void main(String[] args) {
//        int[] prices = {10, 20, 15, 5, 25};
//        int total = 0;
//
//        for (int i = 0; i < prices.length; i++) {
//            total += prices[i];
//        }
//
//        double average = (double) total / prices.length;
//
//        System.out.println("Total: " + total + "; average: " + average);
//    }
//}

// Task 16. Find the number of passing scores
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] scores = new int[6];
//        int passed = 0;
//
//        System.out.println("Enter 6 scores (0-100):");
//        for (int i = 0; i < scores.length; i++) {
//            scores[i] = scanner.nextInt();
//            if (scores[i] >= 60) {
//                passed++;
//            }
//        }
//
//        System.out.println("Passed: " + passed);
//    }
//}

// Task 17. Create a doubled array
//public class Main {
//    public static void main(String[] args) {
//        int[] arr = {1, 3, 5, 2, 4, 6};
//        int[] doubled = new int[arr.length];
//
//        for (int i = 0; i < arr.length; i++) {
//            doubled[i] = arr[i] * 2;
//        }
//
//        System.out.print("Original array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.print("\nDoubled array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(doubled[i] + " ");
//        }
//    }
//}
// Task 18. Check two arrays position by position
//public class Main {
//    public static void main(String[] args) {
//        int[] arr1 = {1, 2, 3, 4, 5, 6};
//        int[] arr2 = {1, 8, 3, 9, 5, 0};
//        int matches = 0;
//
//        for (int i = 0; i < arr1.length; i++) {
//            if (arr1[i] == arr2[i]) {
//                matches++;
//            }
//        }
//        System.out.print("First array: ");
//        for (int i = 0; i < arr1.length; i++) {
//            System.out.print(arr1[i] + " ");
//        }
//        System.out.print("\nSecond array: ");
//        for (int i = 0; i < arr2.length; i++) {
//            System.out.print(arr2[i] + " ");
//        }
//            System.out.println("\nMatches: " + matches);
//    }
//}
// Task 19. Sum each row of a matrix
//public class Main {
//    public static void main(String[] args) {
//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//
//        for (int i = 0; i < matrix.length; i++) {
//            int rowSum = 0;
//            for (int j = 0; j < matrix[i].length; j++) {
//                rowSum += matrix[i][j];
//            }
//            System.out.println("Row " + i + " sum: " + rowSum);
//        }
//    }
//}
// Task 20. Find the maximum in each row
public class Main {
    public static void main(String[] args) {
        int[][] matrix = {
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };

        for (int i = 0; i < matrix.length; i++) {
            int max = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Row " + i + " max: " + max);
        }
    }
}

