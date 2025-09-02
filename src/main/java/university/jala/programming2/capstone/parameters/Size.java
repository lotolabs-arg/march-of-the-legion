package university.jala.programming2.capstone.parameters;

public class Size extends Parameter {
    private int size;

    public Size(String[] args) {
        super(ParametersRereference.SIZE, args);
        processValue();
    }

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

    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.size + "";

        return target + " " + splitter + " " + value;
    }
}
