import java.util.Scanner;
import java.util.Random;

class Sea_battle {
    
    public static void printBoard(char[][] board, boolean hideShips) {
        System.out.println("   0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                if (hideShips && board[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char[][] player = new char[10][10];
        char[][] computer = new char[10][10];

        char ship = 'S';
        char water = '~';
        char hit = 'X';
        char miss = 'o';

        int playerShips = 3;
        int computerShips = 3;
        int playerShots = 0;
        int computerShots = 0;

        // вада
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                player[i][j] = water;
                computer[i][j] = water;
            }
        }

        // игрок ship
        System.out.println("Place your 3 ships (row and column 0-9):");
        for (int i = 0; i < 3; i++) {
            System.out.println("Ship #" + (i + 1));
            
            System.out.print("Row (0-9): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                i--;
                continue;
            }
            int r = sc.nextInt();

            System.out.print("Column (0-9): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                i--;
                continue;
            }
            int c = sc.nextInt();

            if (r < 0 || r > 9 || c < 0 || c > 9) {
                System.out.println("Coordinates out of bounds! Try again.");
                i--;
            } else if (player[r][c] == ship) {
                System.out.println("This cell is already taken! Try again.");
                i--;
            } else {
                player[r][c] = ship;
            }
        }

        // компьютер ship 
        for (int i = 0; i < 3; i++) {
            int r = random.nextInt(10);
            int c = random.nextInt(10);
            if (computer[r][c] == ship) {
                i--;
            } else {
                computer[r][c] = ship;
            }
        }

        // сама игра
        while (playerShips > 0 && computerShips > 0) {
            System.out.println("--- YOUR BOARD ---");
            printBoard(player, false);
            System.out.println("--- COMPUTER BOARD ---");
            printBoard(computer, true);
            System.out.println("Your place: " + playerShips + " | Computer place: " + computerShips);

            // Ход игрока
            boolean validShot = false;
            while (!validShot) {
                System.out.println("Your turn to shoot!");
                System.out.print("Row (0-9): ");
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input!");
                    sc.next();
                    continue;
                }
                int r = sc.nextInt();

                System.out.print("Column (0-9): ");
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input!");
                    sc.next();
                    continue;
                }
                int c = sc.nextInt();

                if (r < 0 || r > 9 || c < 0 || c > 9) {
                    System.out.println("Invalid coordinates! Must be 0-9.");
                } else if (computer[r][c] == hit || computer[r][c] == miss) {
                    System.out.println("You already shot there! Try again.");
                } else {
                    validShot = true;
                    playerShots++;
                    System.out.println("Your shot: row " + r + ", column " + c);
                    if (computer[r][c] == ship) {
                        System.out.println("Hit!");
                        computer[r][c] = hit;
                        computerShips--;
                    } else {
                        System.out.println("Miss.");
                        computer[r][c] = miss;
                    }
                }
            }

            if (computerShips == 0) {
                break;
            }

            // Ход компьютера
            boolean compValidShot = false;
            while (!compValidShot) {
                int r = random.nextInt(10);
                int c = random.nextInt(10);

                if (player[r][c] != hit && player[r][c] != miss) {
                    compValidShot = true;
                    computerShots++;
                    System.out.println("Computer shot: row " + r + ", column " + c);
                    if (player[r][c] == ship) {
                        System.out.println("Computer Hit!");
                        player[r][c] = hit;
                        playerShips--;
                    } else {
                        System.out.println("Computer Miss.");
                        player[r][c] = miss;
                    }
                }
            }
        }

        // леди и жентльмены, победила дружба...
        System.out.println("=== GAME OVER ===");
        if (computerShips == 0) {
            System.out.println("YOU WIN! Valid shots taken: " + playerShots);
        } else {
            System.out.println("COMPUTER WINS! Valid shots taken: " + computerShots);
        }
        
        System.out.println("Final Computer Board:");
        printBoard(computer, false);
        sc.close();
    }
}
