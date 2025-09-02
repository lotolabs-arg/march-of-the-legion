package university.jala.programming2.capstone.troop;

import university.jala.programming2.capstone.parameters.ParameterProcessor;
import university.jala.programming2.capstone.soldiers.Soldiers;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

public class Troop {
    private final Soldiers[][] troop;
    private final ParameterProcessor parameters;
    private final Random random;

    public Troop(String[] args) {
        this.parameters = new ParameterProcessor(args);

        System.out.println("\n" + parameters + "\n");

        int size = parameters.getSize();
        this.troop = new Soldiers[size][size];
        this.random = new Random();

        int total = Arrays.stream(parameters.getUnits()).sum();

        if (total > size * size) throw new  IllegalArgumentException("Too many soldiers (" + total + ") for battlefield size " + size * size);

        setSoldiers();
    }

    private boolean isEmpty(int axisX, int axisY) {
        return troop[axisX][axisY] == null;
    }

    private boolean isFull() {
        for (Soldiers[] row : troop) {
            for (Soldiers soldier : row) {
                if (soldier == null) return false;
            }
        }
        return true;
    }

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

    private void setSoldiers() {
        PriorityQueue<Soldiers> units = new PriorityQueue<>(Comparator.comparingInt(Soldiers::getPoints));

        units.addAll(Arrays.asList(Soldiers.values()));

        for (int quantity : parameters.getUnits()) {
            Soldiers unit = units.poll();

            for (int u = 0; u < quantity; u++) {
                setSoldier(unit);
            }
        }
    }

    private Soldiers[][] getTroop() {
        return troop;
    }
}
