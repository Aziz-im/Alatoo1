package Lesson9Projects;

import java.util.Scanner;

public class Battleship {

    static Scanner sc = new Scanner(System.in);

    static char[][] createBoard() {
        char[][] b = new char[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                b[i][j] = '⚪';
            }
        }
        return b;
    }

    static void show(char[][] me, char[][] pc) {
        System.out.println("  Your board                            Computer board");
        System.out.println("  0  1  2  3  4  5  6  7  8  9           0  1  2  3  4  5  6  7  8  9");
        for (int i = 0; i < 10; i++) {

            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                System.out.print(me[i][j] + " ");
            }

            System.out.print("    ");

            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                if (pc[i][j] == '⚓') System.out.print("⚪ ");
                else System.out.print(pc[i][j] + " ");
            }
            System.out.println();
        }
    }

    static boolean correct(int r, int c) {
        return r >= 0 && r <= 9 && c >= 0 && c <= 9;
    }

    static void placeMyShips(char[][] b) {
        int n = 0;
        while (n < 3) {
            System.out.print("Ship " + (n + 1) + " (row col): ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if (!correct(r, c)) {
                System.out.println("Wrong coordinates");
            } else if (b[r][c] == '⚓') {
                System.out.println("Already a ship here");
            } else {
                b[r][c] = '⚓';
                n++;
            }
        }
    }

    static void placePcShips(char[][] b) {
        int n = 0;
        while (n < 3) {
            int r = (int) (Math.random() * 10);
            int c = (int) (Math.random() * 10);
            if (b[r][c] != '⚓') {
                b[r][c] = '⚓';
                n++;
            }
        }
    }

    static boolean myShot(char[][] pc) {
        while (true) {
            System.out.print("Your shot (row col): ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if (!correct(r, c)) {
                System.out.println("Wrong coordinates");
            } else if (pc[r][c] == '✅' || pc[r][c] == '❌') {
                System.out.println("You already shot here");
            } else if (pc[r][c] == '⚓') {
                pc[r][c] = '✅';
                System.out.println("Hit!");
                return true;
            } else {
                pc[r][c] = '❌';
                System.out.println("Miss.");
                return false;
            }
        }
    }

    static boolean pcShot(char[][] me) {
        while (true) {
            int r = (int) (Math.random() * 10);
            int c = (int) (Math.random() * 10);
            if (me[r][c] != '✅' && me[r][c] != '❌') {
                System.out.println("Computer shot: row " + r + ", column " + c);
                if (me[r][c] == '⚓') {
                    me[r][c] = '✅';
                    System.out.println("Hit!");
                    return true;
                } else {
                    me[r][c] = '❌';
                    System.out.println("Miss.");
                    return false;
                }
            }
        }
    }

    public static void main(String[] args) {
        char[][] me = createBoard();
        char[][] pc = createBoard();

        placeMyShips(me);
        placePcShips(pc);

        int myShips = 3, pcShips = 3, myShots = 0, pcShots = 0;

        while (myShips > 0 && pcShips > 0) {
            System.out.println("\nYour board:");
            show(me, pc);


            myShots++;
            if (myShot(pc)) pcShips--;
            if (pcShips == 0) break;

            pcShots++;
            if (pcShot(me)) myShips--;
        }

        if (pcShips == 0) System.out.println("You win! Shots: " + myShots);
        else System.out.println("Computer wins! Shots: " + pcShots);
    }
}