import java.util.Scanner;

class hw_Assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        int[] a = {5, -3, 8, -1, 0, 12, -7, 4, 9, -2};
        int replacements = 0;

        System.out.print("Original: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
            if (a[i] < 0) {
                a[i] = 0;
                replacements++;
            }
        }
        System.out.println();

        System.out.print("Modified: ");
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Replacements: " + replacements);
        System.out.println();

        // Task 2
        int[] b = {10, 25, 8, 30, 15, 30, 67};
        System.out.print("Array: ");
        for (int num : b) {
            System.out.print(num + " ");
        }
        System.out.println();

        int firstLargest = b[0];
        for (int i = 1; i < b.length; i++) {
            if (b[i] > firstLargest) {
                firstLargest = b[i];
            }
        }

        int secondLargest = Integer.MIN_VALUE;
        boolean foundSecond = false;
        for (int i = 0; i < b.length; i++) {
            if (b[i] != firstLargest && b[i] > secondLargest) {
                secondLargest = b[i];
                foundSecond = true;
            }
        }

        if (foundSecond) {
            System.out.println("Largest: " + firstLargest);
            System.out.println("Second largest: " + secondLargest);
        } else {
            System.out.println("No second largest distinct number.");
        }
        System.out.println();

        // Task 3
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("Original: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Enter index to remove: ");
        int choose = sc.nextInt();

        if (choose >= 0 && choose < numbers.length) {
            for (int i = choose; i < numbers.length - 1; i++) {
                numbers[i] = numbers[i + 1];
            }
            System.out.print("Updated: ");
            for (int i = 0; i < numbers.length - 1; i++) {
                System.out.print(numbers[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Invalid index.");
        }
        System.out.println();

        // Task 4
        int[] d = {4, 7, 2, 4, 9, 7, 1, 2, 8, 4};
        boolean[] visited = new boolean[d.length];
        boolean hasDuplicates = false;

        System.out.print("Array: ");
        for (int num : d) {
            System.out.print(num + " ");
        }
        System.out.println();

        for (int i = 0; i < d.length; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < d.length; j++) {
                if (d[i] == d[j]) {
                    visited[j] = true;
                    count++;
                }
            }
            if (count > 1) {
                if (!hasDuplicates) {
                    System.out.print("Duplicate numbers: ");
                    hasDuplicates = true;
                }
                System.out.print(d[i] + " ");
            }
        }

        if (!hasDuplicates) {
            System.out.print("No duplicate numbers found.");
        }
        System.out.println();
        
        sc.close();
    }
}
