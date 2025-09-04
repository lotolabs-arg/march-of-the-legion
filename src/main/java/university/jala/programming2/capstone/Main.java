package university.jala.programming2.capstone;

import university.jala.programming2.capstone.utils.Manager;

/**
 * The entry point for the Capstone application.
 * This class contains the {@code main} method which initializes and runs the program
 * by delegating execution to the {@link Manager} class. It ensures that the main logic
 * is kept separate from the boilerplate entry point.
 */
public class Main {
    /**
     * The main method invoked by the Java runtime.
     * This method receives the program arguments and passes them to the
     * {@link Manager#run(String[])} method to start the application.
     *
     * @param args the command-line arguments used to configure the program
     * @throws InterruptedException if execution is interrupted during processing
     */
    public static void main(String[] args) throws InterruptedException {
        Manager.run(args);
    }
}
