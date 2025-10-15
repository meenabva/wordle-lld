package Entity;

public class Tile {

    private Character letter;

    private Colour colour;

    public Tile(){
        this.letter = null;
        this.colour = Colour.BLACK;
    }

    public Character getLetter() {
        return letter;
    }

    public void setLetter(Character letter) {
        this.letter = letter;
    }

    public Colour getColour() {
        return colour;
    }

    public void setColour(Colour colour) {
        this.colour = colour;
    }

    @Override
    public String toString() {
        return colour.getSymbol() + (letter == null ? "_" : letter);
    }
}
