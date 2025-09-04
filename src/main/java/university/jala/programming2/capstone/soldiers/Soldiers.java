package university.jala.programming2.capstone.soldiers;

import university.jala.programming2.capstone.soldiers.units.*;

/**
 * Enum representing different types of {@link Soldier} units.
 * This enum is used to construct arrays and matrices of soldiers,
 * providing flexibility and extensibility. To add a new unit type,
 * simply create a new object in the {@code units} package and
 * add it to this enum. The enum allows the program to automatically
 * handle new unit types without modifying the parameters read logic.
 * Each enum constant wraps a corresponding {@link Soldier} object and
 * provides convenient access to its printable character, point value,
 * and string representation.
 */
public enum Soldiers {
    COMMANDER(new Commander()),
    MEDIC(new Medic()),
    TANK(new Tank()),
    SNIPER(new Sniper()),
    INFANTRY(new Infantry());

    private final Soldier soldier;

    Soldiers(Soldier soldier) {
        this.soldier = soldier;
    }

    public Soldier getSoldier() {
        return soldier;
    }

    public char getPrintableCharacter() {
        return this.soldier.getPrintable();
    }

    public int getPoints() {
        return this.soldier.getPoints();
    }

    @Override
    public String toString() {
        return this.soldier.toString();
    }
}
