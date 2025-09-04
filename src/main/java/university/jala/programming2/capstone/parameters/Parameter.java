package university.jala.programming2.capstone.parameters;

public abstract class Parameter {
    private ParametersRereference parameter;
    private final String target, splitter, value;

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
