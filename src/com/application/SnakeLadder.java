package com.application;

import java.util.Random;
import java.util.Scanner;

public class SnakeLadder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		System.out.println("ENTER PLAYER1 NAME :");
		String name1 = sc.nextLine();
		System.out.println("ENTER PLAYER2 NAME :");
		String name2 = sc.nextLine();
		int player1 = 0;
		int player2 = 0;
		// snakes positions
		int[] snakes = new int[101];
		snakes[99] = 9;
		snakes[70] = 55;
		snakes[52] = 42;
		snakes[25] = 2;
		// ladders positions
		int[] ladders = new int[101];
		ladders[6] = 25;
		ladders[11] = 40;
		ladders[46] = 90;
		ladders[60] = 85;
		int turn = 1;
		while (player1 < 100 && player2 < 100) {
			if (turn == 1) {
				System.out.println("\n" + name1 + "'s turn");
			} else {
				System.out.println("\n" + name2 + "'s turn");
			}
			System.out.println("PRESS 1 TO ROLL THE DICE :");
			int num = sc.nextInt();
			if (num == 1) {
				int dice = r.nextInt(6) + 1;
				System.out.println("DICE ROLLED AND VALUE IS :" + dice);
				if (turn == 1) {
					player1 = move(player1, dice, snakes, ladders);
					System.out.println(name1 + "'s POSITION :" + player1);
				} else {
					player2 = move(player2, dice, snakes, ladders);
					System.out.println(name2 + "'s POSITION :" + player2);
				}
				if (player1 == 100) {
					System.out.println(name1 + " WINS");
					break;
				}
				if (player2 == 100) {
					System.out.println(name2 + " wins");
					break;
				}
				if (turn == 1) {
					turn = 2;
				} else {
					turn = 1;
				}
			} else {
				System.out.println("PLEASE ENTER THE NUMBER 1 TO ROLL THE DICE :");
			}
		}
		sc.close();
	}

	static int move(int position, int dice, int[] snakes, int[] ladders) {
		// doesn't allow after 100
		if (position + dice > 100) {
			return position;
		}
		position = position + dice;
		if (snakes[position] != 0) {
			System.out.println("YOU ARE BITEN BY A SNAKE !!");
			position = snakes[position];
		} else if (ladders[position] != 0) {
			System.out.println("YOU ARE CLIMBING THE LADDER !!");
			position = ladders[position];
		}
		return position;
	}

}
