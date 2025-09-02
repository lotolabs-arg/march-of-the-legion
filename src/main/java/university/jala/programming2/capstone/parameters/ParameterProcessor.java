package university.jala.programming2.capstone.parameters;

public class ParameterProcessor {
    private final String[] args;
    private final Units units;

    public ParameterProcessor(String[] args) {
        this.args = args;
        throwInvalidParametersLength();

        this.units = new Units(args);
    }

    public void throwInvalidParametersLength() {
        if (args.length != 4 && args.length != 5) {
            throw new IllegalArgumentException("To run the program, 4 parameters are required, or 5 if size is specified. Please check the number of parameters entered.");
        }
    }

    public int[] getUnits() {
        return units.getUnits();
    }
}
