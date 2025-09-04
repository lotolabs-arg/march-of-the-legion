package university.jala.programming2.capstone.parameters;

import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing all configurable input parameters for the program.
 * Each parameter can have multiple associated targets. Any parameter
 * defined in this enum must be provided in the initialization command-line
 * arguments; otherwise, the program will throw an exception indicating that
 * a required parameter is missing. This design allows efficient management and
 * easy extension of parameters, as well as the definition of multiple targets
 * per parameter.
 */
public enum ParametersRereference {
    ALGORITHM("algorithm",
            new ArrayList<>(List.of("a"))),

    LIST_TYPE("listType",
            new ArrayList<>(List.of("t"))),

    ORIENTATION("orientation",
            new ArrayList<>(List.of("o"))),

    UNITS("units",
            new ArrayList<>(List.of("u", "r"))),

    SIZE("size",
            new ArrayList<>(List.of("f"))),

    SLEEPER_TIME("sleepTime",
            new ArrayList<>(List.of("s"))),

    SPLITTER("splitter",
            new ArrayList<>(List.of("="))),

    IN_PARAM_SPLITTER("inParamSplitter",
            new ArrayList<>(List.of(",")));

    private final String key;
    private final ArrayList<String> targets;

    ParametersRereference(String key, ArrayList<String> targets) {
        this.key = key;
        this.targets = targets;
    }

    public String getKey() {
        return key;
    }

    public ArrayList<String> getTargets() {
        return targets;
    }
}
