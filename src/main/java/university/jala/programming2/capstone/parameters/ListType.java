package university.jala.programming2.capstone.parameters;

public class ListType extends Parameter {
    private ListTypes list_type;

    public ListType(String[] args) {
        super(ParametersRereference.LIST_TYPE, args);
        processValue();
    }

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

    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.list_type.toString();

        return target + " " + splitter + " " + value;
    }
}
