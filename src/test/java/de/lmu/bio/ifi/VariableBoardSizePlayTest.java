package de.lmu.bio.ifi;

import de.lmu.bio.ifi.basicpackage.BasicBoard;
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
	@DisplayName("player 1 can not move twice")
	public void samePlayerMovesTwicePlayer1() {
		super.samePlayerMovesTwice(BOARD_SIZE, true);
	}

	@Test
	@DisplayName("player 2 can not move twice")
	public void samePlayerMovesTwicePlayer2() {
		super.samePlayerMovesTwice(BOARD_SIZE, false);
	}

	@Test
	@DisplayName("game state is 'running' after first move")
	public void checkGameStateRunning() {
		super.checkGameStateRunning(BOARD_SIZE);
	}

	@Test
	@DisplayName("row win condition detected for player 1")
	public void checkRowWinConditionDetectedPlayer1() {
		super.checkRowWinConditionDetected(BOARD_SIZE, true);
	}

	@Test
	@DisplayName("row win condition detected for player 2")
	public void checkRowWinConditionDetectedPlayer2() {
		super.checkRowWinConditionDetected(BOARD_SIZE, false);
	}

	@Test
	@DisplayName("column win condition detected for player 1")
	public void checkColWinConditionDetectedPlayer1() {
		super.checkColWinConditionDetected(BOARD_SIZE, true);
	}

	@Test
	@DisplayName("column win condition detected for player 2")
	public void checkColWinConditionDetectedPlayer2() {
		super.checkColWinConditionDetected(BOARD_SIZE, false);
	}

	@Test
	@DisplayName("diagonal win condition left to right detected for player 1")
	public void checkDiagonalWinConditionDetectedLeftToRightPlayer1() {
		super.checkDiagonalWinConditionDetectedLeftToRight(BOARD_SIZE, true);
	}

	@Test
	@DisplayName("diagonal win condition left to right detected for player 2")
	public void checkDiagonalWinConditionDetectedLeftToRightPlayer2() {
		super.checkDiagonalWinConditionDetectedLeftToRight(BOARD_SIZE, false);
	}

	@Test
	@DisplayName("diagonal win condition right to left detected for player 1")
	public void checkDiagonalWinConditionDetectedRightToLeftPlayer1() {
		super.checkDiagonalWinConditionDetectedRightToLeft(BOARD_SIZE, true);
	}

	@Test
	@DisplayName("diagonal win condition right to left detected for player 2")
	public void checkDiagonalWinConditionDetectedRightToLeftPlayer2() {
		super.checkDiagonalWinConditionDetectedRightToLeft(BOARD_SIZE, false);
	}

	/**
	 * Check if a draw is detected correctly. This means that there are no empty fields and
	 * no win condition is fulfilled.
	 */
	@Test
	@DisplayName("draw detected")
	public void checkDraw() {
		
		Object gameObject = TestUtils.getNewTicTacToeObject(BOARD_SIZE);

		((Game) gameObject).makeMove(true, 0, 0);
		((Game) gameObject).makeMove(false, 1, 0);
		((Game) gameObject).makeMove(true, 2, 0);
		((Game) gameObject).makeMove(false, 3, 0);
		((Game) gameObject).makeMove(true, 4, 0);

		((Game) gameObject).makeMove(false, 0, 1);
		((Game) gameObject).makeMove(true, 1, 1);
		((Game) gameObject).makeMove(false, 1, 2);
		((Game) gameObject).makeMove(true, 2, 1);
		((Game) gameObject).makeMove(false, 3, 2);

		((Game) gameObject).makeMove(true, 3, 1);
		((Game) gameObject).makeMove(false, 4, 1);
		((Game) gameObject).makeMove(true, 0, 2);
		((Game) gameObject).makeMove(false, 2, 2);
		((Game) gameObject).makeMove(true, 4, 2);

		((Game) gameObject).makeMove(false, 0, 3);
		((Game) gameObject).makeMove(true, 1, 3);
		((Game) gameObject).makeMove(false, 2, 3);
		((Game) gameObject).makeMove(true, 3, 3);
		((Game) gameObject).makeMove(false, 4, 3);

		((Game) gameObject).makeMove(true, 0, 4);
		((Game) gameObject).makeMove(false, 1, 4);
		((Game) gameObject).makeMove(true, 2, 4);
		((Game) gameObject).makeMove(false, 3, 4);
		((Game) gameObject).makeMove(true, 4, 4);

		
		Assertions.assertEquals(GameStatus.DRAW, ((Game) gameObject).gameStatus());
	}
}
