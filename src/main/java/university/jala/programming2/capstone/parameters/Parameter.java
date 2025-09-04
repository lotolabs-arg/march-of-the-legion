package university.jala.programming2.capstone.parameters;

/**
 * Abstract class representing a program parameter.
 * This class provides the logic to parse command-line arguments and
 * extract the target, splitter, and value for a given {@link ParametersRereference}
 * parameter. If a required parameter is missing from the arguments, a
 * {@link RuntimeException} is thrown, except for {@code SIZE}, which defaults
 * to 10.
 */
public abstract class Parameter {
    private ParametersRereference parameter;
    private final String target, splitter, value;

    /**
     * Constructs a {@code Parameter} by parsing the provided command-line arguments.
     * This constructor iterates through {@code args} to find the argument
     * matching one of the targets of the specified parameter from {@link ParametersRereference}. If found,
     * it extracts the target, splitter, and value. If the parameter is {@code SIZE}
     * and not provided, it defaults to 10. For any other missing parameter, a
     * {@link RuntimeException} is thrown.
     *
     * @param parameter the {@link ParametersRereference} to parse
     * @param args      the command-line arguments
     * @throws RuntimeException if the parameter is not found (except for SIZE)
     */
    public Parameter(ParametersRereference parameter, String[] args) {
        for (String arg : args) {
            for (String target : parameter.getTargets()) {
                for (String splitter : ParametersRereference.SPLITTER.getTargets()) {
                    if (arg.toLowerCase().contains(target + splitter)) {
                        this.target = target;
                        this.splitter = splitter;
                        this.value = arg.replace(target + splitter, "");
                        return;
                    }
                }
            }
        }

        if (parameter == ParametersRereference.SIZE) {
            this.target = ParametersRereference.SIZE.getTargets().getFirst();
            this.splitter = ParametersRereference.SPLITTER.getTargets().getFirst();
            this.value = 10 + "";
        } else {
            throw new RuntimeException("Parameter " + parameter.getKey() + " not founded.");
        }
    }

    /**
     * Processes the parameter value.
     * Subclasses must implement this method to define how the extracted
     * {@link #value} is processed.
     */
    public abstract void processValue();

    public String getTarget() {
        return target;
    }

    public String getSplitter() {
        return splitter;
    }

    public String getValue() {
        return value;
    }
}
