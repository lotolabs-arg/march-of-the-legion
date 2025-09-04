package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithms.*;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Represents the {@code ALGORITHM} parameter, which defines the sorting
 * algorithm to be used in the program.
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code ALGORITHM}. Based on the input value, it instantiates
 * the corresponding {@link SortingAlgorithm} implementation. The accepted
 * values are:
 * <ul>
 *     <li>"s" - {@link SelectionSortAlgorithm}</li>
 *     <li>"b" - {@link BubbleSortAlgorithm}</li>
 *     <li>"i" - {@link InsertionSortAlgorithm}</li>
 *     <li>"c" - {@link CountingSortAlgorithm}</li>
 * </ul>
 * An {@link IllegalArgumentException} is thrown if an invalid or unimplemented
 * value is provided.
 */
public class Algorithm extends Parameter {
    /** The selected sorting algorithm */
    private SortingAlgorithm algorithm;

    /** Size of the array to sort */
    private final int size;

    /** Reference to the {@link ArrayTools} utility */
    private final ArrayTools array_tools;

    /**
     * Constructs an {@code Algorithm} parameter and processes its value.
     *
     * @param args        the command-line arguments
     * @param size        the size of the array to sort
     * @param array_tools reference to the {@link ArrayTools} utility
     */
    public Algorithm(String[] args, int size, ArrayTools array_tools) {
        super(ParametersRereference.ALGORITHM, args);
        this.size = size;
        this.array_tools = array_tools;
        processValue();
    }

    /**
     * Processes the {@code ALGORITHM} parameter value.
     * Instantiates the corresponding {@link SortingAlgorithm} implementation
     * based on the input value. Throws an exception if the value is invalid
     * or not implemented.
     *
     * @throws IllegalArgumentException if the value is invalid or unimplemented
     */
    @Override
    public void processValue() {
        String algorithm_value = super.getValue();

        switch (algorithm_value.toLowerCase()) {
            case "s" -> this.algorithm = new SelectionSortAlgorithm(this.size, this.array_tools);
            case "b" -> this.algorithm = new BubbleSortAlgorithm(this.size, this.array_tools);
            case "i" -> this.algorithm = new InsertionSortAlgorithm(this.size, this.array_tools);
            case "c" -> this.algorithm = new CountingSortAlgorithm(this.size, this.array_tools);
            default -> {
                throw new IllegalArgumentException("\"" + algorithm_value + "\" has not been implemented yet or the value is invalid.");
            }
        }
    }

    public SortingAlgorithm getAlgorithm() {
        return algorithm;
    }

    /**
     * Returns a string representation of the {@code ALGORITHM} parameter.
     * Format: target + splitter + algorithm name.
     *
     * @return the formatted string
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.algorithm.toString();

        return target + " " + splitter + " " + value;
    }
}
