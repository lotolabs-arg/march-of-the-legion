package university.jala.programming2.capstone.utils;


import university.jala.programming2.capstone.algorithms.Rotator;
import university.jala.programming2.capstone.parameters.ToolBox;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class Manager {
    private final ToolBox parameters;
    private final ArrayTools array_tools;
    private final Rotator rotator;
    private final Soldiers[][] unsorted_troop;

    private Manager(String[] args) {
        this.parameters = new ToolBox(args);
        this.array_tools = this.parameters.getArrayTools();
        this.rotator = this.parameters.getRotator();
        this.unsorted_troop = this.parameters.getSoldiersManager().getTroop();

        System.out.println("\n" + parameters);
    }

    private Soldiers[][] sortTroop() throws InterruptedException {
        Soldiers[][] sorted = parameters.getAlgorithm().sort(this.unsorted_troop);
        return rotator.rotateTo(parameters.getOrientation(), sorted);
    }

    private void sort() throws InterruptedException {
        System.out.println("\n -Original:");
        this.array_tools.arrayPrint(this.unsorted_troop, "", false);

        System.out.println("\n -Sorting...");
        Thread.sleep(parameters.getMilliseconds());

        Soldiers[][] sorted = sortTroop();

        System.out.println("\n -Sorted:");
        this.array_tools.arrayPrint(sorted, "", false);
    }

    public static void run(String[] args) throws InterruptedException {
        long start = System.nanoTime();

        Manager manager = new Manager(args);
        manager.sort();

        long end = System.nanoTime();

        System.out.println("\n -Execution time: " + (end - start) / 1_000_000 + "ms.");
    }
}
