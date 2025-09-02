package university.jala.programming2.capstone.parameters;

public class ParameterProcessor {
    private final String[] args;
    private final Units units;
    private final Size size;
    private final Algorithm algorithm;
    private final Orientation orientation;

    public ParameterProcessor(String[] args) {
        this.args = args;
        throwInvalidParametersLength();

        this.units = new Units(args);
        this.size = new Size(args);
        this.algorithm = new Algorithm(args);
        this.orientation = new Orientation(args);
    }

    public void throwInvalidParametersLength() {
        int total_parameters_length = ParametersRereference.values().length;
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

    public Algorithm getAlgorithm() {
        return algorithm;
    }

    public Orientations getOrientation() {
        return orientation.getOrientation();
    }
}
