package org.gitlab.zimmerlab;

import org.gitlab.zimmerlab.basicpackage.BasicBoard;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BasicTest {

	/**
	 * Test if a class exists that contains the tictactoe model and implements the game interface.
	 */
	@Test
	@DisplayName("only one model class that implements the game interface exists")
	public void modelClassExists() {
		Assertions.assertNotNull(TestUtils.getTicTacToeClass());
	}

	/**
	 * Test if the model class extends the basic board class.
	 */
	@Test
	@DisplayName("model class extends the basic board class")
	public void modelClassExtendsBasicBoard() {
		Class<?> gameClass = TestUtils.getTicTacToeClass();
		Assertions.assertNotNull(gameClass);
		Assertions.assertTrue(BasicBoard.class.isAssignableFrom(gameClass));
	}

	/**
	 * Test if the model class constructor takes the board size parameter.
	 */
	@Test
	@DisplayName("model class constructor takes board size parameter")
	public void modelClassConstructorBoardSizeParameter() {
		Object gameObject = TestUtils.getNewTicTacToeObject(3);
		Assertions.assertNotNull(gameObject);
	}
}
