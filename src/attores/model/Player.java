package attores.model;

public enum Player {
    WHITE("Fehér", -1),
    BLACK("Fekete", 1);

    private final String name;
    private final int direction;

    Player(String name, int direction) {
        this.name = name;
        this.direction = direction;
    }

    public String getName() { return name; }

    public int getDirection() { return direction; }

    public Player opponent() {
        return this == WHITE ? BLACK : WHITE;
    }
}
