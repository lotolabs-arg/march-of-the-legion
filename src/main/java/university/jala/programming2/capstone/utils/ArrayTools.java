package university.jala.programming2.capstone.utils;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;

/**
 * The {@code ArrayTools} class provides a set of utilities for working with arrays.
 * This class is initialized within the {@link university.jala.programming2.capstone.parameters.ToolBox} and is designed to
 * instantiate all array-related tools that might be needed. Currently, it
 * supports printing functionalities for both single-dimensional and
 * two-dimensional arrays of {@link Soldiers}.
 */
public class ArrayTools {
    private final ListTypes list_type;
    private final long milliseconds;

    public ArrayTools(ListTypes list_type, long milliseconds) {
        this.list_type = list_type;
        this.milliseconds = milliseconds;
    }

    /**
     * Formats a {@code Soldiers} instance for display within an array.
     * If the provided cell is empty, this method returns an asterisk ("*").
     * Otherwise, it returns either the number or character corresponding to
     * the soldier, depending on the type of list being processed
     * (single-dimensional or two-dimensional).
     *
     * @param soldier the {@link Soldiers} instance to format
     * @return a {@code String} representing the formatted soldier or an asterisk
     *         if the cell is empty
     */
    private String formatSoldier(Soldiers soldier) {
        if (soldier == null) {
            return "*";
        }
        return switch (this.list_type) {
            case NUMBER_LIST -> String.valueOf(soldier.getPoints());
            case CHARACTER_LIST -> String.valueOf(soldier.getPrintableCharacter());
        };
    }

    /**
     * Prints a single-dimensional array of {@code Soldiers}.
     * Each element of the array is printed in order. The {@code prev} parameter
     * specifies a string to print before each line, and the {@code wait} parameter
     * determines whether to apply the delay set during application initialization.
     *
     * @param row  the one-dimensional array of {@code Soldiers} to print
     * @param prev a string to print before each line; can be {@code null}
     * @param wait whether to apply the delay between printing steps
     * @throws InterruptedException if the thread is interrupted during a pause
     */
    public void arrayPrint(Soldiers[] row, String prev, boolean wait) throws InterruptedException {
        System.out.print(prev);

        for (Soldiers soldier : row) {
            String printable = " " + String.format("%2s", formatSoldier(soldier));
            System.out.print(printable);
        }
        System.out.println();

        waitConsole(wait);
    }

    /**
     * Prints a two-dimensional array of {@code Soldiers}.
     * Each row of the array is printed in order. The {@code prev} parameter
     * specifies a string to print before each line, and the {@code wait} parameter
     * determines whether to apply the delay set during application initialization.
     *
     * @param board the two-dimensional array of {@code Soldiers} to print
     * @param prev  a string to print before each line; can be {@code null}
     * @param wait  whether to apply the delay between printing steps
     * @throws InterruptedException if the thread is interrupted during a pause
     */
    public void arrayPrint(Soldiers[][] board, String prev, boolean wait) throws InterruptedException {
        for (Soldiers[] row : board) {
            arrayPrint(row, prev, false);
        }

        waitConsole(wait);
    }

    /**
     * Pauses the execution of the console output based on a boolean flag.
     * This method is used internally to avoid code repetition in the
     * {@link #arrayPrint(Soldiers[], String, boolean)} and
     * {@link #arrayPrint(Soldiers[][], String, boolean)} methods. If the
     * {@code wait} parameter is {@code true}, the thread sleeps for the
     * number of milliseconds specified during initialization.
     *
     * @param wait whether to pause execution
     * @throws InterruptedException if the thread is interrupted during sleep
     */
    private void waitConsole(boolean wait) throws InterruptedException {
        if (wait) Thread.sleep(this.milliseconds);
    }
}
