package tictactoe;

import java.util.Scanner;

public class Tic_Tac_Toe_Main {
	static char[][] board = new char[3][3];
	static char player1 ='X', player2 = 'O';
	static boolean game_over;
	static int turn;
	static Scanner scan = new Scanner (System.in);
	static int row;
	static int column;
	

	public static void main(String[] args) {
		play_game();
		}
	public static void play_game() {
		initialize_game();
		display_board();
		take_turns();
	}
	public static boolean check_available(char symbol,int row, int column) {
		if(board[row][column] == player1 || board[row][column] == player2) {
			return false;
		}
		return true;//once something is returned it will end method, could use else, but don't need to.
	}

	//(0,0),(1,1),(2,2)
	//(0,2),(1,1),(2,0)

	public static boolean check_win() {
		//x=88x3=264
		//O=79x3=237

		int vertical_sum = 0;
		int horizontal_sum =0;
		int diagonal_up=0;
		int diagonal_down=0;
		int offset=2;
		for(int i = 0;i<3;i++) {
			for (int j = 0; j<3; j++) {
				horizontal_sum += board [i][j];
				vertical_sum += board[j][i];
				diagonal_down += board[j][j];
				diagonal_up +=board[j][offset-j];
			}



		}


		if(horizontal_sum == 264 || vertical_sum == 264 || diagonal_down== 264 || diagonal_up == 264) {
			System.out.println( "X wins");
			game_over = true;
			return true;
		}
		else if(horizontal_sum == 237 || vertical_sum == 237 || diagonal_down== 237 || diagonal_up == 237) {
			System.out.println( "O wins");
			game_over = true;
			return true;
		}else {
			horizontal_sum = 0;
			vertical_sum = 0;
			diagonal_down = 0;
			diagonal_up = 0;
		}
		/*if((board[0][0] ==symbol && board[0][1] ==board[0][2]==symbol)||
			(board[1][0] ==symbol && board[1][1] ==board[1][2]==symbol)||
			board[2][0] ==symbol && board[2][1] ==board[2][2]==symbol)
	)) {
		System.out.println(symbol+ "wins");
		game_over = true;
		return true;
	}*/
		return false;

	}
	public static void display_board() { 
		for (int row = 0; row < 3 ; row++) {
			for (int column = 0; column <3; column++){
				System.out.print(board[row][column] + " ");
			}
			System.out.println();
		}
	}
	public static int get_user_input_int(Scanner scan,String prompt,int min, int max) {
		int input = min-1;
		while(input < min || input > max) {//while input is less than min and greater than max

			try {
				System.out.println(prompt);
				input = scan.nextInt();
			}catch(Exception e) {
				System.out.println("Invalid data"); 
			}finally {// when it is between min and max scan it and return input



				scan.nextLine();
			}
		}
		return input;
	}//end get user input
	public static void initialize_board() {
		char number = '1';//this is not the number, but a picture of the number, can be incremented
		for(int i = 0;i<3;i++) {
			for (int j = 0; j<3; j++) {
				board[i][j] = number;
				number ++;
			}//end for i
		}//end for j

	}//end initialize_board
	public static void initialize_game() {
		turn = 0;
		game_over = false;
				initialize_board();
	}
	public static void take_turns() {
		while(!game_over && turn < 9) {
			if(turn % 2==0) {
				take_a_turn(player1);
				
			}else {
				take_a_turn(player2);
			}
			turn++;
			display_board();
		}
		
			System.out.println("Game Over");
		}
	
	public static void mark_cell(char symbol,int row,int column) {
		board[row][column] = symbol;
	}//end mark cell


	public static void take_a_turn(char symbol) {
		int cell = 0;
		boolean good_pick = false;
		row = -1;
		column = -1;
		
		while(!good_pick) {
			cell = get_user_input_int(scan, symbol +" Pick an available cell 1-9",1,9);
			
			switch(cell) {
			case 1:
				row = 0;
				column = 0;
				break;
			case 2:
				row = 0;
				column = 1;
				break;
			case 3:
				row = 0;
				column = 2;
				break;
			case 4:
				row = 1;
				column = 0;
				break;
			case 5:
				row = 1;
				column = 1;
				break;
			case 6:
				row = 1;
				column = 2;
				break;
			case 7:
				row = 2;
				column = 0;
				break;
			case 8:
				row = 2;
				column = 1;
				break;
			case 9:
				row = 2;
				column = 2;
				break;
			default:
				System.out.println("Invalid cell");
				//cannot make vectors in case statements only used for atomic values(each value is unique)
				//can use char as case, cannot use boolean expression
			}
			good_pick = check_available(symbol, row, column);
		}
		mark_cell(symbol,row,column);
	}
}
//lower case and upper case are different
//2 dimensional array does not have to be square called a jagged array
//data structure (heap)
