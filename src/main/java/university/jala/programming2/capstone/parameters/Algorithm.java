package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithms.*;
import university.jala.programming2.capstone.utils.ArrayTools;

public class Algorithm extends Parameter {
    private SortingAlgorithm algorithm;
    private final int size;
    private final ArrayTools array_tools;

    public Algorithm(String[] args, int size, ArrayTools array_tools) {
        super(ParametersRereference.ALGORITHM, args);
        this.size = size;
        this.array_tools = array_tools;
        processValue();
    }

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

    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.algorithm.toString();

        return target + " " + splitter + " " + value;
    }
}
