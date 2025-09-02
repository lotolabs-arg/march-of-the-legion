package university.jala.programming2.capstone.parameters;

public enum Orientations {
    TO_NORTH("To north"),
    TO_SOUTH("To south"),
    TO_EAST("To east"),
    TO_WEST("To west");

    public final String string;

    Orientations(String string) {
        this.string = string;
    }

    @Override
    public String toString() {
        return string;
    }
}
