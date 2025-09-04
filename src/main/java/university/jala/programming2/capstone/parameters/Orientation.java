package university.jala.programming2.capstone.parameters;

/**
 * Represents the {@code ORIENTATION} parameter, which defines the direction
 * for certain operations in the program.
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code ORIENTATION}. The accepted values are "n", "s",
 * "e", or "w", representing north, south, east, and west respectively.
 * An {@link IllegalArgumentException} is thrown if an invalid value is provided.
 */
public class Orientation extends Parameter {
    /** The selected orientation */
    private Orientations orientation;

    /**
     * Constructs an {@code Orientation} parameter and processes its value.
     *
     * @param args the command-line arguments
     */
    public Orientation(String[] args) {
        super(ParametersRereference.ORIENTATION, args);
        processValue();
    }

    /**
     * Processes the {@code ORIENTATION} parameter value.
     * Converts the argument string to the corresponding {@link Orientations}
     * enum constant. Throws an exception if the value is invalid.
     *
     * @throws IllegalArgumentException if the value is not "n", "s", "e", or "w"
     */
    @Override
    public void processValue() {
        String orientation_value = super.getValue();

        switch (orientation_value.toLowerCase()) {
            case "n" -> this.orientation = Orientations.TO_NORTH;
            case "s" -> this.orientation = Orientations.TO_SOUTH;
            case "e" -> this.orientation = Orientations.TO_EAST;
            case "w" -> this.orientation = Orientations.TO_WEST;
            default -> {
                throw new IllegalArgumentException("Invalid orientation value: " + orientation_value);
            }
        }
    }

    public Orientations getOrientation() {
        return this.orientation;
    }


    /**
     * Returns a string representation of the {@code ORIENTATION} parameter.
     * Format: target + splitter + orientation value.
     *
     * @return the formatted string
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.orientation.toString();

        return target + " " + splitter + " " + value;
    }
}
