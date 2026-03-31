package Model;

public class Player {
    private int id;
    private String name;
    private Character symbol;

    public Player(int id, String name, Character symbol) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Character getSymbol() {
        return symbol;
    }
}
