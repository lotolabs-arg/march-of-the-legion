package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.algorithmsV2.SortingAlgorithm;

public class ParameterProcessor {
    private final String[] args;
    private final Units units;
    private final Size size;
    private final Orientation orientation;
    private final ListType list_type;
    private final SleeperTime sleeper_time;
    private final Algorithm algorithm;

    public ParameterProcessor(String[] args) {
        this.args = args;
        throwInvalidParametersLength();

        this.units = new Units(args);
        this.size = new Size(args);
        this.orientation = new Orientation(args);
        this.list_type = new ListType(args);
        this.sleeper_time = new SleeperTime(args);
        this.algorithm = new Algorithm(
                args,
                this.size.getSize(),
                this.list_type.getListType(),
                this.sleeper_time.getMilliseconds()
        );
    }

    public void throwInvalidParametersLength() {
        int total_parameters_length = ParametersRereference.values().length - 2;
        if (args.length != (total_parameters_length - 1) && args.length != total_parameters_length) {
            throw new IllegalArgumentException("To run the program, " + (total_parameters_length - 1) + " parameters are required, or " + (total_parameters_length) + " if size is specified. Please check the number of parameters entered.");
        }
    }

    public int[] getUnits() {
        return this.units.getUnits();
    }

    public int getSize() {
        return this.size.getSize();
    }

    public SortingAlgorithm getAlgorithm() {
        return this.algorithm.getAlgorithm();
    }

    public Orientations getOrientation() {
        return this.orientation.getOrientation();
    }

    public ListTypes getListType() {
        return this.list_type.getListType();
    }

    public long getMilliseconds() {
        return this.sleeper_time.getMilliseconds();
    }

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
