package university.jala.programming2.capstone.parameters;

public class Orientation extends Parameter {
    private Orientations orientation;

    public Orientation(String[] args) {
        super(ParametersRereference.ORIENTATION, args);
        processValue();
    }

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

    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.orientation.toString();

        return target + " " + splitter + " " + value;
    }
}
