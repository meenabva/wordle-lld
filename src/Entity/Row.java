package Entity;

import java.util.ArrayList;
import java.util.List;

public class Row {

    private List<Tile> tiles;

    private int length;

    public Row(){
        this.length = 5;
        this.tiles = new ArrayList<>(this.length);
        for(int i = 0; i < this.length; i ++){
            tiles.add(new Tile());
        }
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public void setTiles(List<Tile> tiles) {
        this.tiles = tiles;
    }

    public boolean addWordToRow(String word, String expectedWord){
        if(word.length() != 5){
            throw new RuntimeException("Word is longer than the accepted length");
        }
        int greenTilesCount = 0;
        for(int i = 0; i < length; i ++){
            tiles.get(i).setLetter(word.charAt(i));
            Colour colour = null;
            if(expectedWord.charAt(i) == word.charAt(i)) {
                colour = Colour.GREEN;
                greenTilesCount ++;
            } else if (expectedWord.contains(String.valueOf(word.charAt(i)))) {
                colour = Colour.YELLOW;
            } else {
                colour = Colour.GREY;
            }
            tiles.get(i).setColour(colour);
        }
        if(greenTilesCount == length){
            return true;
        }
        return false;
    }

    public void displayRow() {
        for (Tile tile : tiles) {
            System.out.print(tile + " ");
        }
        System.out.println();
    }
}
