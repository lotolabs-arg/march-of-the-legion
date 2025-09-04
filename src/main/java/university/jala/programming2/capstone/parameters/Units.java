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
