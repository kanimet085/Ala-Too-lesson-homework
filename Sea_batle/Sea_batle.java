import java.util.Scanner;
import java.util.Random;

class Sea_batle{

    public static void printBoard(char [][] player){
        
        for(int i = 0; i < player.length; i++){
            System.out.println();
            for(int j = 0; j < player.length; j++){
                System.out.print(player[i][j] + " ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        char [][] player = new char[10][10];
        char [][] program = new char[10][10];
        char ship = 'S';
        char water = '~';
        char hit = 'X';
        char miss = 'o';
        int pl1 = 1;
        int pl2 = 1;
        int pr1 = 1;
        int pr2 = 1;
        int hit1 = 1;
        int hit2 = 1;
        int prHealth = 3;
        int plHealth = 3;
        for(int i = 0; i < player.length; i++){
            for(int j = 0; j < player.length; j++){
                player[i][j] = water;
            }
        }
        for(int i = 0; i < program.length; i++){
            for(int j = 0; j < program.length; j++){
                program[i][j] = water;
            }
        }

        // выбор игрока

        System.out.println("shoose the plase of ship");
        System.out.println("first column; second row:    ");
        for(int i = 0; i < 3; i++){

            System.out.println();

            System.out.println("number of ship is  " + (i + 1));

            System.out.println();
            
            System.out.print("column:    ");
            if(!sc.hasNextInt()){
                System.out.println("incorrect number write number between 0-9");
                i--;
                sc.next();
                continue;
            } else{
                pl1 = sc.nextInt();
            }
            System.out.print("row:    ");
            if (!sc.hasNextInt()){
                System.out.println("incorrect number write number between 0-9");
                i--;
                sc.next();
                continue;
            } else{
                pl2 = sc.nextInt();
            }
            
            if(pl1 < 0 || pl1 > 9 || pl2 < 0 || pl2 > 9){
                System.out.println();
                System.out.println("invalid index of column or row");
                System.out.println("please, choose the another num");
                i--;
            } else if (player[pl2][pl1] == ship){
                System.out.println();
                System.out.println("Is this seat taken");
                System.out.println("please, choose the another place");
                i--;
            } else {
                player[pl2][pl1] = ship;
            }
        }

        // вывод поля игрока

        printBoard(player);

        // выбор программы

        for(int i = 0; i < 3; i++){

            pr1 = random.nextInt(10);
            pr2 = random.nextInt(10);
            
            if(program[pr1][pr2] == ship){
                i--;
            } else {
                program[pr1][pr2] = ship;
            }
        }

        
        
        sc.close();
    }
}
