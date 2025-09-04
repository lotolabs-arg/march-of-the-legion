package university.jala.programming2.capstone.soldiers;

/**
 * Abstract class representing a generic {@code Soldier} unit.
 * This class provides the common structure and behavior for all soldier types,
 * allowing the creation of similar units that can be easily managed.
 * Each soldier has a name, a printable character for display purposes,
 * and a point value.
 */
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
