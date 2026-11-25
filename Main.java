import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };

        // part 7

        // for(int i = 0; i < a.length; i++){
        //     int columnSum = 0;
        //     for(int j = 0; j < a[i].length; j++){
        //     columnSum += a[j][i];
        //     }
        //     System.out.println("column: " + i + ": " + columnSum);
        // }

        // part 8

        // System.out.print("Write a number:  ");
        // int num = scanner.nextInt();
        // System.out.println("");
        // int count = 0;
        
        // for(int i = 0; i < a.length; i++){
        //     for(int j = 0; j < a[i].length; j++){
        //         if(a[i][j] > num){
        //             count++;
        //         }
        //     }
        // }
        // System.out.println("count number great is:  " + count);

        // part 9

        // System.out.print("Write a number:  ");
        // int num = scanner.nextInt();
        // int rowV = 0;
        // int columnV = 0;
        // boolean validate = false;

        // for(int i = 0; i < a.length; i++){
        //     for(int j = 0; j < a[i].length; j++){
        //         if(num == a[i][j]){
        //             rowV = j;
        //             columnV = i;
        //             validate = true;
        //             break;
        //         }
        //     }
        //     if(validate){
        //         break;
        //     }
        // }
        // if(validate){
        //     System.out.println("row index:  " + rowV );
        //     System.out.println("columnV index:  " + columnV );
        // } else {
        //     System.out.println("not found");
        // }

        // part 10

        // int sum = 0;
        // int d = 1;

        // for (int i = 0; i < a.length; i++) {
        //     System.out.print(d + ": ");
        //     d++;
        //     sum += a[i][i];
        //     System.out.println(a[i][i]);
        // }
        // System.out.println("");
        // System.out.println(sum);

        // part 11

        int[][] b = {
            {1, 2, -3},
            {4, -6, 6},
            {7, -8, 9}
        };


        // System.out.println("before:  ");

        // for(int i = 0; i < b.length; i++){
        //     System.out.println();
        //     for(int j = 0; j < b[i].length; j++){
        //         System.out.print(b[i][j] + " ");
        //     }
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println("after:  ");

        // for(int i = 0; i < b.length; i++){
        //     System.out.println();
        //     for(int j = 0; j < b[i].length; j++){
        //         if(b[i][j] < 0){
        //             b[i][j] = 0;
        //         }
        //         System.out.print(b[i][j] + " ");
        //     }
        // }

        // part 12

        int[][] g = {
            {40, 30, 35, 53},
            {47, 60, 65, 59},
            {74, 82, 90, 100}
        };

        // int allSum = 0;
        // int allCount = 0;
        // double allResult = 0.0;
        // int sum = 0;
        // int count = 0;
        // double result = 0.0;
        // int max = g[0][0];



        // for(int i = 0; i < g.length; i++){
        //     System.out.println();
        //     for(int j = 0; j < g[i].length; j++){
        //         sum += g[i][j];
        //         count++;
        //         if(g[i][j] > max){
        //             max = g[i][j];
        //         }
        //         allSum += g[i][j];
        //         allCount++;
        //     }
        //     result = sum / count;
        //     System.out.println(result);
        //     result = 0;
        //     count = 0;
        //     sum = 0;
        // }
        // System.out.println();
        // System.out.println(max);
        // System.out.println();
        // allResult = allSum / allCount;
        // System.out.println(allResult);

    }
}
