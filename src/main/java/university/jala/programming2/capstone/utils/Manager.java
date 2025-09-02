package university.jala.programming2.capstone.utils;


import university.jala.programming2.capstone.algorithms.Rotator;
import university.jala.programming2.capstone.parameters.ParameterProcessor;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.troop.Troop;

public class Manager {
    private final ParameterProcessor parameters;
    private final Soldiers[][] unsorted_troop;

    private Manager(String[] args) {
        this.parameters = new ParameterProcessor(args);

        System.out.println("\n" + parameters);

        this.unsorted_troop = new Troop(parameters).getTroop();
    }

    private void sort() throws InterruptedException {
        System.out.println("\n -Original:");
        ArrayPrinter.arrayPrint(this.unsorted_troop, parameters.getListType(), 0);

        Soldiers[][] sorted = parameters.getAlgorithm().sort(this.unsorted_troop);
        sorted = Rotator.rotateTo(parameters.getOrientation(), sorted);

        System.out.println("\n -Sorted:");
        ArrayPrinter.arrayPrint(sorted, parameters.getListType(), 0);
    }

    public static void run(String[] args) throws InterruptedException {
        long start = System.nanoTime();

        Manager manager = new Manager(args);
        manager.sort();

        long end = System.nanoTime();

        System.out.println("\n -Execution time: " + (end - start) / 1_000_000 + "ms.");
    }
}
