import java.util.Scanner;
class Practic{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // part 1
        int[] a = {4, 7, 9, 2, 5, 8, 1, 6};
        for(int i = 0; i < a.length; i += 2){

        System.out.println(a[i]);
        }

        // part 2

        int[] b = {3, -2, 0, 7, -4, 5, 9, 0, 7 ,8};
        int sum = 0;
        for(int i : b){
            if(i > 0){
                sum += i;
            }
        }
        System.out.println(sum);

        // part 3

        int[] c = new int[8];
        int num = 0;
        int count = 0;
        for(int i = 0; i < c.length; i++){
            num = scanner.nextInt();
            c[i] = num;
        }

        for(int i = 0; i < c.length; i++){
            if(c[i] >= 10 && c[i] <= 20){
                count++;
            }
        }
        System.out.println(count);

        // part 4

        int[] d = {8,3,5,3,9,2,6};

        int index = 0;
        int min = d[0];

        for(int i = 0; i < d.length; i++){
            if(min > d[i]){
                min = d[i];
                index = i;
            }
        }
        System.out.println("min: " + min);
        System.out.println("index: " + index);

        // part 5

        int[] g = {1,4,-2,0,8,3};


        for(int i = 0; i < g.length; i++){
            g[i] += 5;
        }
        for(int i = 0; i < g.length; i++){
            System.out.print(g[i] + " ");
        }
        System.out.println();

        // part 6

        int[] ar = {6,9,3,8,6,10,2,7};
        int first = ar[0];
        count = 0; 

        for(int i = 0; i < ar.length; i++){
            if(first < ar[i]){
                count++;
            }
        }
        System.out.println(count);

        // part 7

        int[] arr = {3,8,5,2,7,4,9,6};
        int countEven = 0;
        for(int i : arr){
            if(i % 2 == 0){
                countEven++;
            }
        }
        int[] arr2 = new int[countEven];

        index = 0; 
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                arr2[index] = arr[i];
                System.out.print(arr2[index] + " ");
                index++;
            }
        }
        System.out.println();

        // part 8

        int[] t = {18,20,22,19,21,24,16};

        double result = 0;
        int great = 0;
        sum = 0;
        count = 0;
        for(int i : t){
            count++;
            sum += i;
        }
        result = sum / count;

        for(int i : t){
            if(result < i){
                great++;
            }
        }
        System.out.println("everage is  " + result);
        System.out.println("count above the everage  " + great);

        // part 9

        int[][] array = {
            {1,2,3},
            {4,5,6}
        };
        for(int i = 0; i < array.length; i++){
            for(int j = 0; j < array[i].length; j++){
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        // part 10 

        int kani[][] = {
            {0,2,3},
            {4,0,6},
            {0,8,0}
        };
        count = 0;
        for(int i = 0; i < kani.length; i++){
            for(int j = 0; j < kani[i].length; j++){
                if (kani[i][j] == 0){
                    count++;
                }
            }
        }
        System.out.println("value = 0 is:  " + count);

        scanner.close();
    }
}