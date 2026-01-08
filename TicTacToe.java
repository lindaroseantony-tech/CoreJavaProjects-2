/**
 * 
 */
package ticTacToe;

/**
 * 
 */
public class TicTacToe {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GameBoard gb=new GameBoard();
		gb.loadGameBoard(gb.getGameBoard());
		
		PlayGame pg=new PlayGame();
		pg.playTicTacToe();

	}

}
