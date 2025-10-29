package de.lmu.bio.ifi;

public class AI {
    public int[] makeMove(TicTacToe game){

        int[][] board=game.getBoard();

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3 ; x++) {
            if (board[y][x]==0){return new int[]{x,y};} //setzt aufs erste freie Feld
            }
        }
        
        return null;
    }
}
