package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithms.Rotator;
import university.jala.programming2.capstone.algorithms.SortingAlgorithm;
import university.jala.programming2.capstone.soldiers.SoldiersManager;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * The {@code ToolBox} class serves as a centralized container for all program
 * parameters and utilities.
 * It initializes and validates all parameter classes ({@link Units}, {@link Size},
 * {@link Orientation}, {@link ListType}, {@link SleeperTime}, {@link Algorithm})
 * and also constructs associated tools such as {@link ArrayTools}, {@link Rotator},
 * and {@link SoldiersManager}. This class ensures that all components are
 * properly instantiated and accessible via getter methods.
 */
public class ToolBox {
    private final String[] args;
    private final Units units;
    private final Size size;
    private final Orientation orientation;
    private final ListType list_type;
    private final SleeperTime sleeper_time;
    private final Algorithm algorithm;
    private final ArrayTools array_tools;
    private final Rotator rotator;
    private final SoldiersManager soldiers_manager;

    /**
     * Constructs a {@code ToolBox} and initializes all program parameters and tools.
     *
     * @param args the command-line arguments
     * @throws IllegalArgumentException if the number of parameters is incorrect
     */
    public ToolBox(String[] args) {
        this.args = args;
        throwInvalidParametersLength();

        this.units = new Units(args);
        this.size = new Size(args);
        this.orientation = new Orientation(args);
        this.list_type = new ListType(args);
        this.sleeper_time = new SleeperTime(args);

        this.array_tools = new ArrayTools(
                this.getListType(),
                this.getMilliseconds());

        this.algorithm = new Algorithm(
                args,
                this.size.getSize(),
                this.array_tools
        );

        this.rotator = new Rotator(
                this.getAlgorithm());

        this.soldiers_manager = new SoldiersManager(
                this.getSize(),
                this.getUnits());
    }

    /**
     * Checks whether the number of command-line parameters is valid.
     *
     * @throws IllegalArgumentException if the number of parameters is incorrect
     */
    public void throwInvalidParametersLength() {
        int total_parameters_length = ParametersRereference.values().length - 2;
        if (args.length != (total_parameters_length - 1) && args.length != total_parameters_length) {
            throw new IllegalArgumentException("To run the program, " + (total_parameters_length - 1) + " parameters are required, or " + (total_parameters_length) + " if size is specified. Please check the number of parameters entered.");
        }
    }

    /** @return the array of unit counts */
    public int[] getUnits() {
        return this.units.getUnits();
    }

    /** @return the battlefield size */
    public int getSize() {
        return this.size.getSize();
    }

    /** @return the delay in milliseconds */
    public long getMilliseconds() {
        return this.sleeper_time.getMilliseconds();
    }

    /** @return the sorting algorithm */
    public SortingAlgorithm getAlgorithm() {
        return this.algorithm.getAlgorithm();
    }

    /** @return the selected orientation */
    public Orientations getOrientation() {
        return this.orientation.getOrientation();
    }

    /** @return the selected list type */
    public ListTypes getListType() {
        return this.list_type.getListType();
    }

    /** @return the {@link ArrayTools} instance */
    public ArrayTools getArrayTools() {
        return this.array_tools;
    }

    /** @return the {@link Rotator} instance */
    public Rotator getRotator() {
        return this.rotator;
    }

    /** @return the {@link SoldiersManager} instance */
    public SoldiersManager getSoldiersManager() {
        return this.soldiers_manager;
    }

    /**
     * Returns a string representation of all initialized parameters.
     *
     * @return a formatted string containing all parameter values
     */
    @Override
    public String toString() {
        return "Parameters: \n" +
                "\t" + algorithm.toString() + "\n" +
                "\t" + list_type.toString() + "\n" +
                "\t" + orientation.toString() + "\n" +
                "\t" + units.toString() + "\n" +
                "\t" + sleeper_time.toString() + "\n" +
                "\t" + size.toString();
    }
}
