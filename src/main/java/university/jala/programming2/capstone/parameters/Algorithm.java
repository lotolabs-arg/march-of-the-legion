package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithmsV2.*;

public class Algorithm extends Parameter {
    private SortingAlgorithm algorithm;
    private int size;
    private ListTypes type;
    private long milliseconds;

    public Algorithm(String[] args, int size, ListTypes type, long milliseconds) {
        super(ParametersRereference.ALGORITHM, args);
        this.size = size;
        this.type = type;
        this.milliseconds = milliseconds;
        processValue();
    }

    @Override
    public void processValue() {
        String algorithm_value = super.getValue();

        switch (algorithm_value.toLowerCase()) {
            case "s" -> this.algorithm = new SelectionSortAlgorithm(this.size, this.type, this.milliseconds);
            case "b" -> this.algorithm = new BubbleSortAlgorithm(this.size, this.type, this.milliseconds);
            case "i" -> this.algorithm = new InsertionSortAlgorithm(this.size, this.type, this.milliseconds);
            case "c" -> this.algorithm = new CountingSortAlgorithm(this.size, this.type, this.milliseconds);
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
