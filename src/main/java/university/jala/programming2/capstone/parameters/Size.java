package university.jala.programming2.capstone.parameters;

/**
 * Represents the {@code SIZE} parameter, which defines the size of the battlefield.
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code SIZE}.
 * The size value must be an integer between 5 and 1000, otherwise an
 * {@link IllegalArgumentException} is thrown.
 */
public class Size extends Parameter {
    /** Size of the battlefield */
    private int size;

    /**
     * Constructs a {@code Size} parameter and processes its value.
     *
     * @param args the command-line arguments
     */
    public Size(String[] args) {
        super(ParametersRereference.SIZE, args);
        processValue();
    }

    /**
     * Processes the {@code SIZE} parameter value.
     * Converts the argument string to an integer. If the string is empty,
     * the size is set to 0. Throws an exception if the value is not a valid
     * integer or is outside the allowed range (5-1000).
     *
     * @throws IllegalArgumentException if the value is invalid or out of range
     */
    @Override
    public void processValue() {
        String size_value = super.getValue();
        int integer_size = 0;

        if (size_value.isEmpty()) {
            this.size = 0;
            return;
        }

        try {
            integer_size = Integer.parseInt(size_value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("The Size value must be an integer.");
        }

        if(integer_size < 5 || integer_size > 1000) {
            throw new IllegalArgumentException("The Size value must be between 5 and 1000.");
        } else {
            this.size = integer_size;
        }
    }

    public int getSize() {
        return size;
    }

    /**
     * Returns a string representation of the {@code SIZE} parameter.
     * Format: target + splitter + value.
     *
     * @return the formatted string
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.size + "";

        return target + " " + splitter + " " + value;
    }
}
