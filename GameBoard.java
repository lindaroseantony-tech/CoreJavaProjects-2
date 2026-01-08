package ticTacToe;

public class GameBoard {
	private char[][] gameBoard= {{' ','|',' ','|',' '},
			{'-','+','-','+','-'},
			{' ','|',' ','|',' '},
			{'-','+','-','+','-'},
			{' ','|',' ','|',' '}};
	
	public char[][] getGameBoard() {
		return gameBoard;
	}

	public void setGameBoard(char[][] gameBoard) {
		this.gameBoard = gameBoard;
	}

	public void loadGameBoard(char[][] gameboard) {
		setGameBoard(gameboard);
		for(char[] row:gameBoard) {
			for(char column:row) {
				System.out.print(column);
			}
			System.out.println();
		}
	}

}
