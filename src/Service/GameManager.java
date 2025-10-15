package Service;

import Entity.GameBoard;
import Entity.Row;

import Exception.WordNotInAcceptedListException;

import java.util.Set;

public class GameManager {

    private GameBoard gameBoard;

    private int nextRow = 0;

    private int noOfTurn = 5;

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public void setGameBoard(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
    }

    public int getNextRow() {
        return nextRow;
    }

    public void setNextRow(int nextRow) {
        this.nextRow = nextRow;
    }

    public int getNoOfTurn() {
        return noOfTurn;
    }

    public void setNoOfTurn(int noOfTurn) {
        this.noOfTurn = noOfTurn;
    }

    public GameManager(){
        this.gameBoard = new GameBoard("SPOOF");
    }

    public boolean getUserInputWord(String word){
        if(nextRow >= gameBoard.getNoOfRows()){
            System.out.println("Game Over! The word of the day is: " + gameBoard.getWordOfTheDay());
            return true;
        }
        Row row = gameBoard.getRows().get(nextRow);
        if(row.addWordToRow(word, gameBoard.getWordOfTheDay())){
            gameBoard.displayBoard();
            System.out.println("Game won!!");
            return true;
        }
        System.out.println("Current status: ");
        gameBoard.displayBoard();
        nextRow ++;
        return false;
    }
}
