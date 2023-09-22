package org.gitlab.zimmerlab;

import org.gitlab.zimmerlab.basicpackage.BasicBoard;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class VariableBoardSizePlayTest extends PlayTestMethods {

	private final int BOARD_SIZE = 5;

	@Test
	@DisplayName("board size parameter of constructor")
	public void checkBoardSize() {
		super.checkBoardSize(BOARD_SIZE);
	}

	@Test
	@DisplayName("first move for player 1")
	public void makeSingleFirstMovePlayer1() {
		super.makeSingleFirstMovePlayer1(BOARD_SIZE);
	}

	@Test
	@DisplayName("first move for player 2")
	public void makeSingleFirstMovePlayer2() {
		super.makeSingleFirstMovePlayer2(BOARD_SIZE);
	}

	@Test
	@DisplayName("x and y coordinate usage")
	public void checkXandYPlayer1() {
		super.checkXandYPlayer1(BOARD_SIZE);
	}

	@Test
	@DisplayName("every possible first move on board handled")
	public void makeAllFirstMoves() {
		super.makeAllFirstMoves(BOARD_SIZE);
	}

	@Test
	@DisplayName("out-of-bounds move left is handled")
	public void moveOutOfBoundsLeft() {
		super.moveOutOfBoundsLeft(BOARD_SIZE);
	}

	@Test
	@DisplayName("out-of-bounds move right is handled")
	public void moveOutOfBoundsRight() {
		super.moveOutOfBoundsRight(BOARD_SIZE);
	}

	@Test
	@DisplayName("out-of-bounds move top is handled")
	public void moveOutOfBoundsTop() {
		super.moveOutOfBoundsTop(BOARD_SIZE);
	}

	@Test
	@DisplayName("out-of-bounds move bottom is handled")
	public void moveOutOfBoundsRightVertical() {
		super.moveOutOfBoundsRightVertical(BOARD_SIZE);
	}

	@Test
	@DisplayName("move on non-empty field of the same player is handled")
	public void occupiedFieldSame() {
		super.occupiedFieldSame(BOARD_SIZE);
	}

	@Test
	@DisplayName("move on non-empty field of the other player is handled")
	public void occupiedFieldOther() {
		super.occupiedFieldOther(BOARD_SIZE);
	}

	@Test
	@DisplayName("game state is 'running' after first move")
	public void checkGameStateRunning() {
		super.checkGameStateRunning(BOARD_SIZE);
	}

	@Test
	@DisplayName("row win condition detected for player 1")
	public void checkRowWinConditionDetectedPlayer1() {
		super.checkRowWinConditionDetectedPlayer1(BOARD_SIZE);
	}

	@Test
	@DisplayName("row win condition detected for player 2")
	public void checkRowWinConditionDetectedPlayer2() {
		super.checkRowWinConditionDetectedPlayer2(BOARD_SIZE);
	}

	@Test
	@DisplayName("column win condition detected for player 1")
	public void checkColWinConditionDetectedPlayer1() {
		super.checkColWinConditionDetectedPlayer1(BOARD_SIZE);
	}

	@Test
	@DisplayName("column win condition detected for player 2")
	public void checkColWinConditionDetectedPlayer2() {
		super.checkColWinConditionDetectedPlayer2(BOARD_SIZE);
	}

	@Test
	@DisplayName("diagonal win condition detected for player 1")
	public void checkDiagonalWinConditionDetectedPlayer1() {
		super.checkDiagonalWinConditionDetectedPlayer1(BOARD_SIZE);
	}

	@Test
	@DisplayName("diagonal win condition detected for player 2")
	public void checkDiagonalWinConditionDetectedPlayer2() {
		super.checkDiagonalWinConditionDetectedPlayer2(BOARD_SIZE);
	}

	/**
	 * Check if a draw is detected correctly. This means that there are no empty fields and
	 * no win condition is fulfilled.
	 */
	@Test
	@DisplayName("draw detected")
	public void checkDraw() {
		
		Object gameObject = TestUtils.getNewTicTacToeObject(BOARD_SIZE);

		((BasicBoard) gameObject).getBoard()[0][0] = 1;
		((BasicBoard) gameObject).getBoard()[0][1] = 2;
		((BasicBoard) gameObject).getBoard()[0][2] = 1;
		((BasicBoard) gameObject).getBoard()[0][3] = 2;
		((BasicBoard) gameObject).getBoard()[0][4] = 1;

		((BasicBoard) gameObject).getBoard()[1][0] = 2;
		((BasicBoard) gameObject).getBoard()[1][1] = 1;
		((BasicBoard) gameObject).getBoard()[1][2] = 1;
		((BasicBoard) gameObject).getBoard()[1][3] = 1;
		((BasicBoard) gameObject).getBoard()[1][4] = 2;

		((BasicBoard) gameObject).getBoard()[2][0] = 1;
		((BasicBoard) gameObject).getBoard()[2][1] = 1;
		((BasicBoard) gameObject).getBoard()[2][2] = 2;
		((BasicBoard) gameObject).getBoard()[2][3] = 2;
		((BasicBoard) gameObject).getBoard()[2][4] = 1;

		((BasicBoard) gameObject).getBoard()[3][0] = 2;
		((BasicBoard) gameObject).getBoard()[3][1] = 2;
		((BasicBoard) gameObject).getBoard()[3][2] = 1;
		((BasicBoard) gameObject).getBoard()[3][3] = 1;
		((BasicBoard) gameObject).getBoard()[3][4] = 2;

		((BasicBoard) gameObject).getBoard()[4][0] = 1;
		((BasicBoard) gameObject).getBoard()[4][1] = 1;
		((BasicBoard) gameObject).getBoard()[4][2] = 2;
		((BasicBoard) gameObject).getBoard()[4][3] = 2;
		((BasicBoard) gameObject).getBoard()[4][4] = 1;
		
		Assertions.assertEquals(GameStatus.DRAW, ((Game) gameObject).gameStatus());
	}
}
