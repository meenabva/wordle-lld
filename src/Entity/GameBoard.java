package Entity;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    private String wordOfTheDay;

    private List<Row> rows;

    private int noOfRows;

    public GameBoard(String wordOfTheDay){
        this.noOfRows = 5;
        this.wordOfTheDay = wordOfTheDay;
        this.rows = new ArrayList<>(noOfRows);
        for(int i = 0; i < noOfRows; i ++){
            rows.add(new Row());
        }
    }

    public String getWordOfTheDay() {
        return wordOfTheDay;
    }

    public void setWordOfTheDay(String wordOfTheDay) {
        this.wordOfTheDay = wordOfTheDay;
    }

    public List<Row> getRows() {
        return rows;
    }

    public void setRows(List<Row> rows) {
        this.rows = rows;
    }

    public int getNoOfRows() {
        return noOfRows;
    }

    public void setNoOfRows(int noOfRows) {
        this.noOfRows = noOfRows;
    }

    public void displayBoard(){
        rows.forEach(Row::displayRow);
    }
}
