package university.jala.programming2.capstone.parameters;

public class SleeperTime extends Parameter {
    private long  milliseconds;

    public SleeperTime(String[] args) {
        super(ParametersRereference.SLEEPER_TIME, args);
        processValue();
    }

    @Override
    public void processValue() {
        String milliseconds_value = super.getValue();
        long long_milliseconds = 0;

        if (milliseconds_value.isEmpty()) {
            this.milliseconds = 0;
            return;
        }

        try {
            long_milliseconds = Long.parseLong(milliseconds_value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("The Sleeper Time value must be an integer.");
        }

        this.milliseconds = long_milliseconds;
    }

    public long getMilliseconds() {
        return milliseconds;
    }

    @Override
    public String toString() {
        String target = super.getTarget();
        String splitter = super.getSplitter();
        String value = this.milliseconds + "ms";

        return target + " " + splitter + " " + value;
    }
}
