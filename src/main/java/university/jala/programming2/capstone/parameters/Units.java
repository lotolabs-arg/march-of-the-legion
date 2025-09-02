package university.jala.programming2.capstone.parameters;

import university.jala.programming2.capstone.soldiers.Soldiers;

public class Units extends Parameter {
    public int[] units;

    public Units(String[] args) {
        super(ParametersRereference.UNITS, args);
        this.units = new int[Soldiers.values().length];
        processValue();
    }

    @Override
    public void processValue() {
        String units_value = super.getValue();
        String[] string_array_of_units = parserizeArg().split(" ");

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

    private String removeNumbers() {
        String units_value = super.getValue();

        for (int i = 0; i <= 9; i++) {
            units_value = units_value.replace(i + "", "");
        }

        return units_value;
    }

    private String checkInParamSplitter() {
        String only_splitters = removeNumbers();

        if (only_splitters.isEmpty()) {
            throw new IllegalArgumentException("No splitter found in value \"units\".");
        }

        if (only_splitters.length() != units.length - 1) {
            throw new IllegalArgumentException("You must have " + units.length + " values to represent the units amount.");
        }

        char expected = only_splitters.charAt(0);

        for (int splitter = 1; splitter < only_splitters.length(); splitter++) {
            if (only_splitters.charAt(splitter) != expected) {
                throw new IllegalArgumentException("All splitters must be the same. Found \"" + only_splitters.charAt(splitter) + "\" instead of \"" + expected + "\".");
            }
        }

        String used_splitter = String.valueOf(expected);
        if (!ParametersRereference.IN_PARAM_SPLITTER.getTargets().contains(used_splitter)) {
            throw new IllegalArgumentException("Used splitter to define each soldier \"" + used_splitter + "\" is not supported.");
        }

        return used_splitter;
    }

    private String parserizeArg() {
        String arg = super.getValue();

        for (String splitter : ParametersRereference.IN_PARAM_SPLITTER.getTargets()) {
            arg = arg.replace(splitter, " ");
        }

        return arg;
    }

    public int[] getUnits() {
        return units;
    }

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
