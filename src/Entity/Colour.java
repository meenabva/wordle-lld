package Entity;

public enum Colour {

    GREEN("🟩"), YELLOW("🟨"), GREY("⬜"), BLACK("⬛");

    private final String symbol;
    Colour(String symbol) { this.symbol = symbol; }
    public String getSymbol() { return symbol; }
}
