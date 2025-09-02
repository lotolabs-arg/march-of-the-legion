package university.jala.programming2.capstone.parameters;

public enum ListTypes {
    NUMBER_LIST("Numbers list"),
    CHARACTER_LIST("Characters list");

    private final String string;

    ListTypes(String string) {
        this.string = string;
    }

    @Override
    public String toString() {
        return string;
    }
}
