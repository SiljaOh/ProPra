package de.lmu.bio.ifi;

import de.lmu.bio.ifi.basicpackage.BasicBoard;
import org.junit.jupiter.api.Assertions;

public abstract class PlayTestMethods {

	/**
	 * Check if the board has actually the given size.
	 */
	public void checkBoardSize(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);
		BasicBoard bb = (BasicBoard) gameObject;

		assert bb != null;
		Assertions.assertNotNull(bb.getBoard());
		Assertions.assertEquals(boardSize, bb.getBoard().length);
		Assertions.assertEquals(boardSize, bb.getBoard()[0].length);
	}

	/**
	 * Make a single first move for player 1 and check if the move is registered correctly.
	 * The board should contain 0 if the field is empty, 1 for player 1 and 2 for player 2.
	 */
	public void makeSingleFirstMovePlayer1(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject).makeMove(true, 2, 2);

		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				if (y == 2 && x == 2) {
					Assertions.assertEquals(1, ((BasicBoard) gameObject).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Make a single first move for player 2 and check if the move is registered correctly.
	 * The board should contain 0 if the field is empty, 1 for player 1 and 2 for player 2.
	 */
	public void makeSingleFirstMovePlayer2(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject).makeMove(false, 2, 2);

		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				if (y == 2 && x == 2) {
					Assertions.assertEquals(2, ((BasicBoard) gameObject).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Check if the x and y coordinates are used correctly.
	 * The x coordinate should be horizontal, y should be vertical.
	 */
	public void checkXandYPlayer1(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean valid = ((Game) gameObject).makeMove(true, 1, 2);

		// the move must be possible because its the first one on an empty board
		Assertions.assertTrue(valid);

		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				if (x == 1 && y == 2) {
					Assertions.assertEquals(1, ((BasicBoard) gameObject).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Make every possible first move and check if the move is registered correctly.
	 */
	public void makeAllFirstMoves(int boardSize) {

		for (int y = 0; y < boardSize; y++) {
			for (int x = 0; x < boardSize; x++) {

				Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

				boolean valid = ((Game) gameObject).makeMove(true, x, y);

				// the move must be possible because its the first one on an empty board
				Assertions.assertTrue(valid);

				for (int y2 = 0; y2 < ((BasicBoard) gameObject).getBoard().length; y2++) {
					for (int x2 = 0; x2 < ((BasicBoard) gameObject).getBoard()[y2].length; x2++) {
						if (x2 == x && y2 == y) {
							Assertions.assertEquals(1, ((BasicBoard) gameObject).getBoard()[y2][x2]);
							continue;
						}
						Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y2][x2]);
					}
				}
			}
		}
	}

	/**
	 * Test if the makeMove method returns false when an out-of-bounds move is made.
	 * The move is made too far on the left.
	 */
	public void moveOutOfBoundsLeft(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean valid = ((Game) gameObject).makeMove(true, -1, 0);

		// the move should not be possible and false must be returned
		Assertions.assertFalse(valid);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Test if the makeMove method returns false when an out-of-bounds move is made.
	 * The move is made too far on the right.
	 */
	public void moveOutOfBoundsRight(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean valid = ((Game) gameObject).makeMove(true, boardSize + 1, 0);

		// the move should not be possible and false must be returned
		Assertions.assertFalse(valid);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Test if the makeMove method returns false when an out-of-bounds move is made.
	 * The move is made too far on the top.
	 */
	public void moveOutOfBoundsTop(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean valid = ((Game) gameObject).makeMove(true, 0, -1);

		// the move should not be possible and false must be returned
		Assertions.assertFalse(valid);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Test if the makeMove method returns false when an out-of-bounds move is made.
	 * The move is made too far on the bottom.
	 */
	public void moveOutOfBoundsRightVertical(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean valid = ((Game) gameObject).makeMove(true, 0, boardSize + 1);

		// the move should not be possible and false must be returned
		Assertions.assertFalse(valid);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Test if the move on an occuppied field of the same player is not allowed.
	 */
	public void occupiedFieldSame(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject).makeMove(true, 1, 1);

		boolean valid = ((Game) gameObject).makeMove(true, 1, 1);

		// the move must not be possible
		Assertions.assertFalse(valid);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				if (x == 1 && y == 1) {
					Assertions.assertEquals(1, ((BasicBoard) gameObject).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Test if the move on an occuppied field of the same player is not allowed.
	 */
	public void occupiedFieldOther(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject).makeMove(true, 1, 1);

		boolean valid1 = ((Game) gameObject).makeMove(false, 1, 1);

		// the move must not be possible
		Assertions.assertFalse(valid1);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject).getBoard()[y].length; x++) {
				if (x == 1 && y == 1) {
					Assertions.assertEquals(1, ((BasicBoard) gameObject).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject).getBoard()[y][x]);
			}
		}

		Object gameObject2 = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject2).makeMove(false, 1, 1);

		boolean valid2 = ((Game) gameObject2).makeMove(true, 1, 1);

		// the move must not be possible
		Assertions.assertFalse(valid2);

		// the board must not change
		for (int y = 0; y < ((BasicBoard) gameObject2).getBoard().length; y++) {
			for (int x = 0; x < ((BasicBoard) gameObject2).getBoard()[y].length; x++) {
				if (x == 1 && y == 1) {
					Assertions.assertEquals(2, ((BasicBoard) gameObject2).getBoard()[y][x]);
					continue;
				}
				Assertions.assertEquals(0, ((BasicBoard) gameObject2).getBoard()[y][x]);
			}
		}
	}

	/**
	 * Check if the makeMove method denies the same player to play twice.
	 *
	 * @param boardSize the size of the quadradic board
	 * @param playerOne true if player 1, else player 2
	 */
	public void samePlayerMovesTwice(int boardSize, boolean playerOne) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		boolean moveValid1 = ((Game) gameObject).makeMove(playerOne, boardSize - 1, boardSize - 1);

		Assertions.assertTrue(moveValid1);

		boolean moveValid2 = ((Game) gameObject).makeMove(playerOne, boardSize - 2, boardSize - 1);

		Assertions.assertFalse(moveValid2);
	}

	/**
	 * Check if the game state is RUNNING after the first move.
	 */
	public void checkGameStateRunning(int boardSize) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		((Game) gameObject).makeMove(true, 1, 1);

		Assertions.assertEquals(GameStatus.RUNNING, ((Game) gameObject).gameStatus());
	}

	/**
	 * Check if the win condition that a row is occupied by the same player is detected correctly.
	 */
	public void checkRowWinConditionDetected(int boardSize, boolean playerOne) {

		for (int y = 0; y < boardSize; y++) {

			int yOther = ((y+1) < boardSize) ? y+1 : 0;

			Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

			for (int x = 0; x < boardSize; x++) {

				((Game) gameObject).makeMove(playerOne, x, y);

				if (x < boardSize - 1) {
					((Game) gameObject).makeMove(!playerOne, x, yOther);
				}
			}

			if (playerOne) {
				Assertions.assertEquals(GameStatus.PLAYER_1_WON, ((Game) gameObject).gameStatus());
			} else {
				Assertions.assertEquals(GameStatus.PLAYER_2_WON, ((Game) gameObject).gameStatus());
			}
		}
	}

	/**
	 * Check if the win condition that a column is occupied by the same player is detected correctly.
	 */
	public void checkColWinConditionDetected(int boardSize, boolean playerOne) {

		for (int x = 0; x < boardSize; x++) {

			int xOther = ((x+1) < boardSize) ? x+1 : 0;

			Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

			for (int y = 0; y < boardSize; y++) {
				((Game) gameObject).makeMove(playerOne, x, y);

				if (y < boardSize - 1) {
					((Game) gameObject).makeMove(!playerOne, xOther, y);
				}
			}

			if (playerOne) {
				Assertions.assertEquals(GameStatus.PLAYER_1_WON, ((Game) gameObject).gameStatus());
			} else {
				Assertions.assertEquals(GameStatus.PLAYER_2_WON, ((Game) gameObject).gameStatus());
			}
		}
	}

	/**
	 * Check if the win condition that a diagonal is occupied by the same player is detected correctly.
	 */
	public void checkDiagonalWinConditionDetectedLeftToRight(int boardSize, boolean playerOne) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		for (int x = 0; x < boardSize; x++) {

			((Game) gameObject).makeMove(playerOne, x, x);

			int xOther = x+1;

			if (xOther < boardSize) {
				((Game) gameObject).makeMove(!playerOne, xOther, x);
			}
		}

		if (playerOne) {
			Assertions.assertEquals(GameStatus.PLAYER_1_WON, ((Game) gameObject).gameStatus());
		} else {
			Assertions.assertEquals(GameStatus.PLAYER_2_WON, ((Game) gameObject).gameStatus());
		}
	}

	/**
	 * Check if the win condition that a diagonal is occupied by the same player is detected correctly.
	 */
	public void checkDiagonalWinConditionDetectedRightToLeft(int boardSize, boolean playerOne) {

		Object gameObject = TestUtils.getNewTicTacToeObject(boardSize);

		for (int x = 0; x < boardSize; x++) {

			((Game) gameObject).makeMove(playerOne, boardSize - 1 - x, x);

			int xOther = x+1;

			if (xOther < boardSize) {
				((Game) gameObject).makeMove(!playerOne, boardSize - 1 - xOther, x);
			}
		}

		if (playerOne) {
			Assertions.assertEquals(GameStatus.PLAYER_1_WON, ((Game) gameObject).gameStatus());
		} else {
			Assertions.assertEquals(GameStatus.PLAYER_2_WON, ((Game) gameObject).gameStatus());
		}
	}
}
