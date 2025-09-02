package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithms.*;

public class Algorithm extends Parameter {
    private SortingAlgorithm algorithm;

    public Algorithm(String[] args) {
        super(ParametersRereference.ALGORITHM, args);
        processValue();
    }

    @Override
    public void processValue() {
        String algorithm_value = super.getValue();

        switch (algorithm_value.toLowerCase()) {
            case "s" -> this.algorithm = new SelectionSortAlgorithm();
            case "b" -> this.algorithm = new BubbleSortAlgorithm();
            case "i" -> this.algorithm = new InsertionSortAlgorithm();
            case "c" -> this.algorithm = new CountingSortAlgorithm();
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
