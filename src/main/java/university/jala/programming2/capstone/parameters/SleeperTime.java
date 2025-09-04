package university.jala.programming2.capstone.parameters;

/**
 * Represents the {@code SLEEPER_TIME} parameter, which defines the delay
 * in milliseconds between printing steps in the program.
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code SLEEPER_TIME}.
 */
public class SleeperTime extends Parameter {
    /** Delay time in milliseconds */
    private long milliseconds;

    /**
     * Constructs a {@code SleeperTime} parameter and processes its value.
     *
     * @param args the command-line arguments
     */
    public SleeperTime(String[] args) {
        super(ParametersRereference.SLEEPER_TIME, args);
        processValue();
    }

    /**
     * Processes the {@code SLEEPER_TIME} parameter value.
     * Converts the argument string to a long integer. Throws
     * an exception if the value is not a valid integer.
     *
     * @throws IllegalArgumentException if the value is not a valid integer
     */
    @Override
    public void processValue() {
        String milliseconds_value = super.getValue();
        long long_milliseconds = 0;

        if (milliseconds_value.isEmpty()) {
            this.milliseconds = 0;
            return;
        }

        try {
            long_milliseconds = Long.parseLong(milliseconds_value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("The Sleeper Time value must be an integer.");
        }

        this.milliseconds = long_milliseconds;
    }

    public long getMilliseconds() {
        return milliseconds;
    }

    /**
     * Returns a string representation of the {@code SLEEPER_TIME} parameter.
     * Format: target + splitter + value with "ms" suffix.
     *
     * @return the formatted string
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.milliseconds + "ms";

        return target + " " + splitter + " " + value;
    }
}
