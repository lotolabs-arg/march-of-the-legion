package university.jala.programming2.capstone.utils;


import university.jala.programming2.capstone.algorithms.Rotator;
import university.jala.programming2.capstone.parameters.ToolBox;
import university.jala.programming2.capstone.soldiers.Soldiers;

/**
 * The {@code Manager} class is responsible for initializing and controlling
 * the execution of the program. Its main purpose is to keep the
 * {@code main} class as clean and minimal as possible by delegating
 * coordination here.
 */
public class Manager {
    private final ToolBox tools;
    private final ArrayTools array_tools;
    private final Rotator rotator;
    private final Soldiers[][] unsorted_troop;

    /**
     * Private constructor for {@code Manager}. This constructor accepts the {@code String[]} arguments passed to the program.
     * It is declared private to prevent direct instantiation from other classes,
     * ensuring that the initialization process is handled internally.
     * The {@link #run(String[])} static method is responsible for creating an
     * instance and serves as the entry point to be invoked by {@link  university.jala.programming2.capstone.Main}.
     *
     * @param args the command-line arguments provided to the program
     */
    private Manager(String[] args) {
        this.tools = new ToolBox(args);
        this.array_tools = this.tools.getArrayTools();
        this.rotator = this.tools.getRotator();
        this.unsorted_troop = this.tools.getSoldiersManager().getTroop();

        System.out.println("\n" + tools);
    }

    /**
     * Sorts a two-dimensional array of {@link Soldiers} according to a specified
     * sorting algorithm. The sorting algorithm is determined by the parameter provided through the
     * {@link ToolBox} class. This method is private and is used internally to
     * sort soldiers.
     *
     * @return a two-dimensional array of {@code Soldiers} sorted according to the
     *         chosen algorithm
     */
    private Soldiers[][] sortTroop() throws InterruptedException {
        Soldiers[][] sorted = tools.getAlgorithm().sort(this.unsorted_troop);
        return rotator.rotateTo(tools.getOrientation(), sorted);
    }

    /**
     * Handles the display of the two-dimensional {@link Soldiers} array.
     * This method prints the original array, prints and introduccion to
     * step-by-step outputs during the sorting process, and finally prints
     * the sorted array once the sorting is complete. It serves as the
     * main method for visualizing the ordering of troops.
     */
    private void sort() throws InterruptedException {
        System.out.println("\n -Original:");
        this.array_tools.arrayPrint(this.unsorted_troop, "", false);

        System.out.println("\n -Sorting...");
        Thread.sleep(tools.getMilliseconds());

        Soldiers[][] sorted = sortTroop();

        System.out.println("\n -Sorted:");
        this.array_tools.arrayPrint(sorted, "", false);
    }

    /**
     * Initializes the {@code Manager} instance and executes the sorting process.
     * This static method takes the command-line arguments ({@code String[] args}),
     * creates an instance of {@code Manager} using these arguments, and calls the
     * {@link #sort()} method to perform and display the troop sorting. After
     * completion, it prints the total execution time, which is measured from the
     * moment just before the {@code Manager} instance is initialized.
     *
     * @param args the command-line arguments provided to the program
     */
    public static void run(String[] args) throws InterruptedException {
        long start = System.nanoTime();

        Manager manager = new Manager(args);
        manager.sort();

        long end = System.nanoTime();

        System.out.println("\n -Execution time: " + (end - start) / 1_000_000 + "ms.");
    }
}
