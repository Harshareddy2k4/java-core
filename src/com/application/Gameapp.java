
package com.application;

import java.util.Scanner;

public class Gameapp {

    static char[][] arr = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static Scanner sc = new Scanner(System.in);

    static String player1;
    static String player2;

    public static void displayBoard() {

        for (int i = 0; i < arr.length; i++) {

            System.out.println("-------------");
            System.out.print("| ");

            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " | ");
            }

            System.out.println();
        }

        System.out.println("-------------");
    }

    public static void getPlayers() {

        System.out.println("Enter Player 1 name:");
        player1 = sc.nextLine();

        System.out.println("Enter Player 2 name:");
        player2 = sc.nextLine();
    }

    public static void playerMove(char symbol, String playerName) {

        boolean valid = false;

        while (!valid) {

            System.out.println(playerName + ", enter your position (1-9):");

            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            int count = 1;

            for (int i = 0; i < 3; i++) {

                for (int j = 0; j < 3; j++) {

                    if (count == position) {

                        if (arr[i][j] == ' ') {
                            arr[i][j] = symbol;
                            valid = true;
                        } else {
                            System.out.println("Box already occupied! Try another position.");
                        }
                    }

                    count++;
                }
            }
        }

        displayBoard();
    }
    public static boolean checkWinner() {
        for (int i = 0; i < 3; i++) {

            if (arr[i][0] != ' ' &&
                arr[i][0] == arr[i][1] &&
                arr[i][1] == arr[i][2]) {

                return true;
            }
        }
        for (int j = 0; j < 3; j++) {

            if (arr[0][j] != ' ' && arr[0][j] == arr[1][j] && arr[1][j] == arr[2][j]) {

                return true;
            }
        }
        if (arr[0][0] != ' ' && arr[0][0] == arr[1][1] && arr[1][1] == arr[2][2]) {

            return true;
        }
        if (arr[0][2] != ' ' && arr[0][2] == arr[1][1] && arr[1][1] == arr[2][0]) {

            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        getPlayers();
        displayBoard();

        int count = 0;
        boolean winner = false;

        while (count < 9) {

            if (count % 2 == 0) {

                playerMove('X', player1);

                if (checkWinner()) {
                    System.out.println("Congratulations " + player1 + "!");
                    System.out.println("PLAYER 1 WINS!");
                    winner = true;
                    break;
                }

            } else {

                playerMove('O', player2);

                if (checkWinner()) {
                    System.out.println("Congratulations " + player2 + "!");
                    System.out.println("PLAYER 2 WINS!");
                    winner = true;
                    break;
                }
            }

            count++;
        }

        if (!winner) {
            System.out.println("MATCH DRAW!");
        }

        System.out.println("GAME OVER!");

        sc.close();
    }
}

