package ticTacToe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class PlayGame {
	
	GameBoard gb=new GameBoard();
	
	char[][] newGameBoard=gb.getGameBoard();
	
	ArrayList<Integer> playerPositions=new ArrayList<Integer>();
	
	ArrayList<Integer> cpuPositions=new ArrayList<Integer>();
	
	static String numberEntered;

	public void playTicTacToe() {
		int numOfTimes=1;
		while(numOfTimes<=9) {
			String userEnteredNumberAndSymbol=getUserInput(numOfTimes);
			char userEnteredNumber=userEnteredNumberAndSymbol.charAt(0);
			char symbol=userEnteredNumberAndSymbol.charAt(2);

			placeGamePiece(userEnteredNumber,symbol);
			String winner=checkWinner();
			if(!winner.equals("")) {
				System.out.println(winner);
				System.exit(0);
			}
			numOfTimes++;
		}

	}

	private String getUserInput(int numOfTimes) {
		String whoseTurn=""; char symbol=' ';
		if(numOfTimes%2==0) {
				whoseTurn="CPU";
				symbol='O';
		}else {
				whoseTurn="Your";
				symbol='X';
		}
		if(whoseTurn.equals("CPU")) {
			do {
				
				Random randomNumber=new Random();
				numberEntered=String.valueOf(randomNumber.nextInt(9)+1);
				
			}while(cpuPositions.contains(Integer.valueOf(numberEntered))||playerPositions.contains(Integer.valueOf(numberEntered)));
				cpuPositions.add(Integer.valueOf(numberEntered));
			System.out.println("CPU played! And moved to "+numberEntered);
		}else {
			int IntegerNumEntered;
			
				System.out.println(whoseTurn+" turn to move");
				System.out.println("Enter number[1-9] ");
				Scanner sc=new Scanner(System.in);
				IntegerNumEntered=sc.nextInt();
				
				while(playerPositions.contains(IntegerNumEntered)||cpuPositions.contains(IntegerNumEntered)) {
					System.out.println(IntegerNumEntered+ " Already taken. Enter number other than "+playerPositions+", "+cpuPositions);
					Scanner sc1=new Scanner(System.in);
					IntegerNumEntered=sc1.nextInt();
				}
			
				numberEntered=String.valueOf(IntegerNumEntered);
			
			playerPositions.add(Integer.valueOf(numberEntered));
		}
//			System.out.println(playerPositions+" "+cpuPositions);
//			while(playerPositions.contains(IntegerNumEntered)||cpuPositions.contains(IntegerNumEntered)) {
//				System.out.println("Position Taken!! Enter a new Position");
//				numberEntered=String.valueOf(sc.nextInt());
//			}
				//char symbol=switchUserAndComputer(numOfTimes);
				

			// TODO Auto-generated method stub
		return numberEntered+" "+symbol;
	}


//	private char switchUserAndComputer(int numOfTimes) {
//		char symbol;
//		if(numOfTimes%2==0) {
//		// TODO Auto-generated method stub
//				symbol='O';
//				cpuPositions.add(Integer.valueOf(numberEntered));
//		}else {
//				symbol='X';
//				playerPositions.add(Integer.valueOf(numberEntered));
//
//		}		
//		return symbol;
//		
//	}

	private void placeGamePiece(char userEnteredNumber, char symbol) {
		
		// TODO Auto-generated method stub
		switch(userEnteredNumber) {
		case '1':
			newGameBoard[0][0]=symbol;
			break;
		case '2':
			newGameBoard[0][2]=symbol;
			break;

		case '3':
			newGameBoard[0][4]=symbol;
			break;
			
		case '4':
			newGameBoard[2][0]=symbol;
			break;
			
		case '5':
			newGameBoard[2][2]=symbol;
			break;
			
		case '6':
			newGameBoard[2][4]=symbol;
			break;
			
		case '7':
			newGameBoard[4][0]=symbol;
			break;
			
		case '8':
			newGameBoard[4][2]=symbol;
			break;
			
		case '9':
			newGameBoard[4][4]=symbol;
			break;
			
		default:
				break;
		}
		gb.loadGameBoard(newGameBoard);

	}
	public String checkWinner() {
		String message="";
		List topRow=Arrays.asList(1,2,3);
		List MiddleRow=Arrays.asList(4,5,6);
		List BottomRow=Arrays.asList(7,8,9);
		List topColumn=Arrays.asList(1,4,7);
		List MiddleColumn=Arrays.asList(2,5,8);
		List BottomColumn=Arrays.asList(3,6,9);
		List leftVertical=Arrays.asList(1,5,9);
		List RightVertical=Arrays.asList(7,5,3);
		
		List<List> winningPositions=new ArrayList<List>();
		winningPositions.add(topRow);
		winningPositions.add(BottomRow);
		winningPositions.add(MiddleRow);
		winningPositions.add(topColumn);
		winningPositions.add(MiddleColumn);
		winningPositions.add(BottomColumn);
		winningPositions.add(RightVertical);
		winningPositions.add(leftVertical);
		
		for(List l:winningPositions) {
			//System.out.println(playerPositions.toString());
			if(playerPositions.containsAll(l)) {
				message= "-------------Congratulations! You won-----------";
			}else if(cpuPositions.containsAll(l)) {
				message="-------------CPU wins,sorry!----------";
			} else if(playerPositions.size()+cpuPositions.size()==9) {
				message= "---------TIE-------------";
			} 
		}
return message;
	}

}
