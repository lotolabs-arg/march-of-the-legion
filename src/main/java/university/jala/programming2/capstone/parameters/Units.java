package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.soldiers.Soldiers;

/**
 * Represents the {@code UNITS} parameter and processes the number of units
 * for each type of soldier.
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code UNITS}, converting it into an integer array that
 * specifies the quantity of each {@link Soldiers} type. It validates the input
 * length and ensures all values are numeric.
 */
public class Units extends Parameter {
    /** Array storing the quantity of each type of soldier */
    public int[] units;

    /**
     * Constructs a {@code Units} parameter and initializes the units array.
     *
     * @param args the command-line arguments
     */
    public Units(String[] args) {
        super(ParametersRereference.UNITS, args);
        this.units = new int[Soldiers.values().length];
        processValue();
    }

    /**
     * Processes the {@code UNITS} parameter value.
     * Splits the argument value into individual unit counts and populates
     * the {@code units} array. Throws an exception if the number of values
     * does not match the number of soldier types or if any value is invalid.
     *
     * @throws RuntimeException if the number of values does not match the soldier types
     * @throws IllegalArgumentException if a value cannot be parsed as an integer
     */
    @Override
    public void processValue() {
        String units_value = super.getValue();
        String[] string_array_of_units = parseArg().split(" ");

        if (string_array_of_units.length != this.units.length)
            throw new RuntimeException("You must have " + units.length + " values to represent the units amount.");

        int index = 0;
        for (String unit : string_array_of_units) {
            try {
                this.units[index++] = Integer.parseInt(unit);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid unit value: " + unit);
            }
        }
    }

    /**
     * Parses the raw argument string by replacing in-parameter splitters
     * with spaces for easier processing.
     *
     * @return the cleaned argument string with spaces
     */
    private String parseArg() {
        String arg = super.getValue();

        for (String splitter : ParametersRereference.IN_PARAM_SPLITTER.getTargets()) {
            arg = arg.replace(splitter, " ");
        }

        return arg;
    }

    public int[] getUnits() {
        return units;
    }

    /**
     * Returns a string representation of the {@code UNITS} parameter.
     * The format is: target + splitter + unit values separated by commas.
     *
     * @return a formatted string of the parameter and its values
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        StringBuilder value = new StringBuilder();

        for (int i = 0; i < this.units.length; i++) {
            value.append(this.units[i]);

            if (i < this.units.length - 1) {
                value.append(", ");
            }
        }

        return target + " " + splitter + " " + value;
    }
}
