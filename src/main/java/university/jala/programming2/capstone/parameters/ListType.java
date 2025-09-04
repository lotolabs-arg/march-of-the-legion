package university.jala.programming2.capstone.parameters;

/**
 * Represents the {@code LIST_TYPE} parameter, which defines the type of list
 * to be used in the program (numbers or characters).
 * This class extends {@link Parameter} and parses the command-line argument
 * corresponding to {@code LIST_TYPE}. The accepted values are "n" for
 * {@link ListTypes#NUMBER_LIST} and "c" for {@link ListTypes#CHARACTER_LIST}.
 * An {@link IllegalArgumentException} is thrown if an invalid value is provided.
 */
public class ListType extends Parameter {
    /** The selected list type */
    private ListTypes list_type;

    /**
     * Constructs a {@code ListType} parameter and processes its value.
     *
     * @param args the command-line arguments
     */
    public ListType(String[] args) {
        super(ParametersRereference.LIST_TYPE, args);
        processValue();
    }

    /**
     * Processes the {@code LIST_TYPE} parameter value.
     * Converts the argument string to the corresponding {@link ListTypes} enum
     * constant. Throws an exception if the value is invalid.
     *
     * @throws IllegalArgumentException if the value is not "n" or "c"
     */
    @Override
    public void processValue() {
        String list_type_value = super.getValue();

        switch (list_type_value.toLowerCase()) {
            case "n" -> this.list_type = ListTypes.NUMBER_LIST;
            case "c" -> this.list_type = ListTypes.CHARACTER_LIST;
            default -> {
                throw new IllegalArgumentException("\"" + list_type_value + "\" is not a valid list type, you must enter \"n\" for numbers or \"c\" for characters.");
            }
        }
    }

    public ListTypes getListType() {
        return list_type;
    }

    /**
     * Returns a string representation of the {@code LIST_TYPE} parameter.
     * Format: target + splitter + list type value.
     *
     * @return the formatted string
     */
    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.list_type.toString();

        return target + " " + splitter + " " + value;
    }
}
