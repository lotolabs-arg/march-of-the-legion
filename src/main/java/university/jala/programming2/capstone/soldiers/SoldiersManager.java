package university.jala.programming2.capstone.soldiers;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * The {@code SoldiersManager} class (formerly known as {@code Troop}) is responsible
 * for organizing and placing {@link Soldier} units randomly on an {@code n x n} board.
 * This class allows the creation and arrangement of the desired units, ensuring
 * that the board is populated according to the specified rules and quantities.
 * It centralizes the logic for troop management and placement, making it easier
 * to handle armies in the program.
 */
public class SoldiersManager {
    private final Soldiers[][] troop;
    private final int[] units;
    private final Random random;

    /**
     * Constructs a {@code SoldiersManager} instance for a battlefield of given size.
     * This constructor initializes the manager with the specified battlefield size
     * and an array representing the number of each type of soldier to place. It
     * calculates the total number of units and throws an
     * {@link IllegalArgumentException} if the total exceeds the capacity of the
     * battlefield (size × size). If no exception occurs, it proceeds to populate
     * the battlefield by calling {@link #setSoldiers()}.
     *
     * @param battlefield_size the size of the battlefield (n × n)
     * @param units an array representing the number of each type of soldier
     * @throws IllegalArgumentException if the total number of soldiers exceeds
     *         the battlefield capacity
     */
    public SoldiersManager(int battlefield_size, int[] units) {
        this.units = units;
        this.troop = new Soldiers[battlefield_size][battlefield_size];
        this.random = new Random();

        int total = Arrays.stream(units).sum();

        if (total > battlefield_size * battlefield_size) throw new  IllegalArgumentException("Too many soldiers (" + total + ") for battlefield size " + battlefield_size * battlefield_size);

        setSoldiers();
    }

    /**
     * Checks whether a specific cell in the troop array is empty.
     * This method verifies if the position at the given coordinates
     * ({@code axisX}, {@code axisY}) within the two-dimensional {@code troop}
     * array contains a soldier or is empty.
     *
     * @param axisX the X-coordinate (row) of the cell to check
     * @param axisY the Y-coordinate (column) of the cell to check
     * @return {@code true} if the cell is empty, {@code false} otherwise
     */
    private boolean isEmpty(int axisX, int axisY) {
        return troop[axisX][axisY] == null;
    }

    /**
     * Checks whether the entire battlefield is fully occupied.
     * This method iterates through the {@code troop} array and returns
     * {@code true} if every cell contains a soldier, or {@code false} if
     * there is at least one empty cell. It is particularly useful before
     * placing a new soldier using {@link #setSoldiers()}.
     *
     * @return {@code true} if the battlefield is full, {@code false} otherwise
     */
    private boolean isFull() {
        for (Soldiers[] row : troop) {
            for (Soldiers soldier : row) {
                if (soldier == null) return false;
            }
        }
        return true;
    }

    /**
     * Places a single {@code Soldier} on the battlefield at a random empty position.
     * This method first checks if the battlefield is full using {@link #isFull()}.
     * If the battlefield is already full, it throws a {@link RuntimeException}.
     * Otherwise, it randomly selects coordinates until an empty cell is found and
     * places the given {@code Soldier} there.
     *
     * @param soldier the {@code Soldier} to place on the battlefield
     * @throws RuntimeException if the battlefield is already full
     */
    private void setSoldier(Soldiers soldier) {
        if (isFull()) {
            throw new RuntimeException("The battlefield got filled up.");
        }

        int axisX, axisY;
        do {
            axisX = this.random.nextInt(this.troop.length);
            axisY = this.random.nextInt(this.troop.length);
        } while (!isEmpty(axisX, axisY));

        this.troop[axisX][axisY] = soldier;
    }

    /**
     * Populates the entire battlefield with {@code Soldiers}.
     * This method uses a {@link PriorityQueue} to order the soldiers
     * from lowest to highest point value, ensuring that units are placed
     * according to the program's intended logic. It iterates through the
     * quantities specified in the {@code units} array and places each
     * soldier on a random empty position using {@link #setSoldier(Soldiers)}.
     * The use of a {@link PriorityQueue} allows the program to automatically
     * handle new soldier types added to the {@code Soldiers} enum without
     * requiring modifications to the placement logic.
     */
    private void setSoldiers() {
        PriorityQueue<Soldiers> units = new PriorityQueue<>(Comparator.comparingInt(Soldiers::getPoints));

        units.addAll(Arrays.asList(Soldiers.values()));

        for (int quantity : this.units) {
            Soldiers unit = units.poll();

            for (int u = 0; u < quantity; u++) {
                setSoldier(unit);
            }
        }
    }

    /**
     * Returns the two-dimensional array representing the battlefield.
     * Each cell in the array contains a {@code Soldier} or is {@code null}
     * if the position is empty.
     *
     * @return the {@code Soldiers[][]} array representing the battlefield
     */
    public Soldiers[][] getTroop() {
        return troop;
    }
}
