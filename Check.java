import java.util.Scanner;
class Check{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // part 1

        // int[] nums1 = {5, -3, 0, 8, -1, 0, 12, -7, 4, 2};
        // int countPos = 0;
        // int countNeg = 0;
        // int countZero = 0;

        // System.out.print("Array: ");
        // for(int num : nums1 ){
        //     System.out.print(num + " ");
        //     if (num > 0){
        //         countPos++; 
        //     } else if (num < 0){
        //         countNeg++;
        //     } else {
        //         countZero++;
        //     }
        // }
        // System.out.println(""); // air
        // System.out.println("Positive: " + countPos);
        // System.out.println("Negative: " + countNeg);
        // System.out.println("Zero: " + countZero);

        // part 2

        // int[] nums2 = {12, 5, 28, 3, 19, 7, 15, 9};
        // int LargestIndex = 0;
        // int SmallestIndex = 0;
        // int Largest = nums2[0];  // обьевили
        // int Smallest = nums2[0];  // обьевили
        // int i; // обьевил

        // System.out.print("Array: ");
        // for(i = 0; i < nums2.length; i++){
        //     System.out.print(nums2[i] + " ");

        //     if (nums2[i] > Largest){
        //         Largest = nums2[i];
        //         LargestIndex = i;
        //     } else if (nums2[i] < Smallest){
        //         Smallest = nums2[i];
        //         SmallestIndex = i;
        //     }


        // }
        // System.out.println(""); // air
        // System.out.println("Largest: " + Largest + " at index " + LargestIndex);
        // System.out.println("Smallest: " + Smallest + " at index " + SmallestIndex);

        // part 3

        // int[] nums3 = {10, 20, 30, 40, 50, 60};
        // int count = nums3.length;
        // double sum = 0;
        // double result = 0;
        // int greet = 0;

        // System.out.print("Array: ");
        // for (int num : nums3){
        //     System.out.print(num + " ");
        //     sum += num; // 210
        // }

        // result = sum / count; // 35.0

        // for (int num : nums3){
        //     if (num > result){
        //         greet++; // 3
        //     }
        // }

        // System.out.println(""); // air
        // System.out.println("Average: " + result);
        // System.out.println("Numbers above average: " + greet);

        // part 4

        // int[] nums4 = {3, 8, 12, 5, 9, 2, 7};

        // System.out.print("Original: ");
        // for(int num : nums4){
        //     System.out.print(num + " ");
        // }

        // System.out.println(""); // air

        // System.out.print("Reversed: ");
        // for(int i = nums4.length - 1; i >= 0; i--){
        //     System.out.print(nums4[i] + " ");
        // }

        // part 5

        int[] array = new int[5];
        int count = 0;
        int passed = 0;
        int failed = 0;
        int num;
        int i;
        double sum = 0;
        double result = 0;

        for (i = 0; i < 5; i++){
            num = scanner.nextInt();
            if (num <= 100 && num >= 60){
                array[i] = num;
                passed++;
                count++;
            } else if (num >= 0 && num < 60){
                array[i] = num;
                failed++;
                count++;
            } else {
                System.out.println("Invalid, number: from 0-100 \n Write number again");
                i--;
            }
        }

        System.out.print("Scores: ");
        if (i == 5){
            for(int arr : array){
                System.out.print(arr + " ");
                sum += arr;
            }
        }
        result = sum / count;

        System.out.println(""); // air
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Average: " + result);
    }
}