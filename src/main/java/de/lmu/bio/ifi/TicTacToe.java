package de.lmu.bio.ifi;

import de.lmu.bio.ifi.Game;
import de.lmu.bio.ifi.GameStatus;
import de.lmu.bio.ifi.basicpackage.BasicBoard;

import static de.lmu.bio.ifi.GameStatus.*;

public class TicTacToe extends BasicBoard implements Game {


    public TicTacToe(int size) {

        this.board= new int[size][size];
    }
    private boolean lastPlayerOne;
    private boolean firstMove = true;

    @Override
    public boolean makeMove(boolean playerOne, int x, int y) {
        if (x < 0 || y < 0 || y >= board.length || x >= board.length) {
            return false;
        }
        if (board[y][x] != 0) {
            return false;
        }
        if (!firstMove && lastPlayerOne == playerOne) {
            return false;
        }
        board[y][x] = playerOne ? 1 : 2;
        lastPlayerOne = playerOne;
        firstMove = false;
        return true;
    }

    @Override
    public GameStatus gameStatus() {
        int n = board.length;

        // Reihen (horizontal)
        for (int y = 0; y < n; y++) {
            int first = board[y][0];
            if (first != 0) {
                boolean win = true;
                for (int x = 1; x < n; x++) {
                    if (board[y][x] != first) {
                        win = false;
                        break;
                    }
                }
                if (win) return first == 1 ? PLAYER_1_WON : PLAYER_2_WON;
            }
        }

        // Spalten (vertikal)
        for (int x = 0; x < n; x++) {
            int first = board[0][x];
            if (first != 0) {
                boolean win = true;
                for (int y = 1; y < n; y++) {
                    if (board[y][x] != first) {
                        win = false;
                        break;
                    }
                }
                if (win) return first == 1 ? PLAYER_1_WON : PLAYER_2_WON;
            }
        }

        // Hauptdiagonale
        int first = board[0][0];
        if (first != 0) {
            boolean win = true;
            for (int i = 1; i < n; i++) {
                if (board[i][i] != first) {
                    win = false;
                    break;
                }
            }
            if (win) return first == 1 ? PLAYER_1_WON : PLAYER_2_WON;
        }

        // Nebendiagonale
        first = board[0][n-1];
        if (first != 0) {
            boolean win = true;
            for (int i = 1; i < n; i++) {
                if (board[i][n-1-i] != first) {
                    win = false;
                    break;
                }
            }
            if (win) return first == 1 ? PLAYER_1_WON : PLAYER_2_WON;
        }

        // freie Felder?
        for (int y = 0; y < n; y++) {
            for (int x = 0; x < n; x++) {
                if (board[y][x] == 0) return RUNNING;
            }
        }

        return DRAW;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                char symbol;
                switch (board[i][j]) {
                    case 1: symbol = 'X'; break;
                    case 2: symbol = 'O'; break;
                    default: symbol = '-';
                }
                sb.append(symbol);
                if (j < board[i].length - 1) {
                    sb.append(" | ");
                }
            }
            sb.append("\n");
            if (i < board.length - 1) {
                sb.append("---".repeat(board.length));
                sb.append("\n");
            }
        }
        return sb.toString();
    }

}