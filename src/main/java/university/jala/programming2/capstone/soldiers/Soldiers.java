package university.jala.programming2.capstone.soldiers;

import university.jala.programming2.capstone.soldiers.units.*;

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
