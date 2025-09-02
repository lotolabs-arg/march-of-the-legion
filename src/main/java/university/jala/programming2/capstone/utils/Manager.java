package university.jala.programming2.capstone.utils;


import university.jala.programming2.capstone.algorithmsV2.Rotator;
import university.jala.programming2.capstone.parameters.ParameterProcessor;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.troop.Troop;

public class Manager {
    private final ParameterProcessor parameters;
    private final Soldiers[][] unsorted_troop;
    private final Rotator rotator;

    private Manager(String[] args) {
        this.parameters = new ParameterProcessor(args);
        this.rotator = new Rotator(parameters.getAlgorithm());

        System.out.println("\n" + parameters);

        this.unsorted_troop = new Troop(parameters).getTroop();
    }

    private void sort() throws InterruptedException {
        System.out.println("\n -Original:");
        ArrayTools.arrayPrint(this.unsorted_troop, parameters.getListType(), "");

        System.out.println("\n -Sorting...");
        Thread.sleep(parameters.getMilliseconds());
        Soldiers[][] sorted = parameters.getAlgorithm().sort(this.unsorted_troop);
        sorted = rotator.rotateTo(parameters.getOrientation(), sorted);

        System.out.println("\n -Sorted:");
        ArrayTools.arrayPrint(sorted, parameters.getListType(), "");
    }

    public static void run(String[] args) throws InterruptedException {
        long start = System.nanoTime();

        Manager manager = new Manager(args);
        manager.sort();

        long end = System.nanoTime();

        System.out.println("\n -Execution time: " + (end - start) / 1_000_000 + "ms.");
    }
}
