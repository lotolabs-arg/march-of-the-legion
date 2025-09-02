package university.jala.programming2.capstone.soldiers;

public abstract class Soldier {
    private final String name;
    private final char printable;
    private final int points;

    public Soldier(String name, char printable, int points) {
        this.name = name;
        this.printable = printable;
        this.points = points;
    }

    public char getPrintable() {
        return printable;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return name;
    }
}
