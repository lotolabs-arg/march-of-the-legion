package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithms.SortingAlgorithm;

public class ParameterProcessor {
    private final String[] args;
    private final Units units;
    private final Size size;
    private final Algorithm algorithm;
    private final Orientation orientation;
    private final ListType list_type;

    public ParameterProcessor(String[] args) {
        this.args = args;
        throwInvalidParametersLength();

        this.units = new Units(args);
        this.size = new Size(args);
        this.algorithm = new Algorithm(args);
        this.orientation = new Orientation(args);
        this.list_type = new ListType(args);
    }

    public void throwInvalidParametersLength() {
        int total_parameters_length = ParametersRereference.values().length - 2;
        if (args.length != (total_parameters_length - 1) && args.length != total_parameters_length) {
            throw new IllegalArgumentException("To run the program, " + (total_parameters_length - 1) + " parameters are required, or " + (total_parameters_length) + " if size is specified. Please check the number of parameters entered.");
        }
    }

    public int[] getUnits() {
        return units.getUnits();
    }

    public int getSize() {
        return size.getSize();
    }

    public SortingAlgorithm getAlgorithm() {
        return algorithm.getAlgorithm();
    }

    public Orientations getOrientation() {
        return orientation.getOrientation();
    }

    public ListTypes getListType() {
        return list_type.getListType();
    }

    @Override
    public String toString() {
        return "Parameters: \n" +
                "\t" + algorithm.toString() + "\n" +
                "\t" + list_type.toString() + "\n" +
                "\t" + orientation.toString() + "\n" +
                "\t" + units.toString() + "\n" +
//                "\t" + sleeper_time.toString() + "\n" +
                "\t" + size.toString();
    }
}
