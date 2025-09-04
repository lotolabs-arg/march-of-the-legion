package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Abstract base class for all sorting algorithms used in the program.
 * This class provides common utilities for handling the battlefield board,
 * including flattening a 2D {@link Soldiers} array to a 1D array, restoring
 * it back to 2D, and printing each step of the sorting process using
 * {@link ArrayTools}.
 */
public abstract class SortingAlgorithm {
    private final int size;
    private final ArrayTools array_tools;
    private int step;

    public SortingAlgorithm(int size, ArrayTools array_tools) {
        this.size = size;
        this.array_tools = array_tools;
        this.step = 0;
    }

    /**
     * Flattens a 2D {@link Soldiers} array (board) into a 1D array,
     * preserving the order of soldiers and skipping empty cells.
     * Also prints the step after flattening.
     *
     * @param board the 2D array of soldiers
     * @return a 1D array containing all non-null soldiers
     * @throws InterruptedException if printing is interrupted
     */
    public Soldiers[] flattenBoard(Soldiers[][] board) throws InterruptedException {
        int soldiers = 0;
        for (Soldiers[] row : board) {
            for (Soldiers s : row) {
                if (s != null) soldiers++;
            }
        }

        Soldiers[] flat_board = new Soldiers[soldiers];
        int index = 0;
        for (Soldiers[] row : board) {
            for (Soldiers s : row) {
                if (s != null) {
                    flat_board[index] = s;

                    index++;
                }
            }
        }

        printStep(flat_board);

        return flat_board;
    }

    /**
     * Restores a 1D {@link Soldiers} array back into a 2D board of size
     * {@code size x size}. It ensures that soldiers are placed sequentially
     * by points and prints each step.
     *
     * @param flat_board the 1D array of soldiers
     * @return a 2D array representing the battlefield
     * @throws InterruptedException       if printing is interrupted
     * @throws IllegalArgumentException   if there are too many soldiers to fit
     */
    public Soldiers[][] desFlattenBoard(Soldiers[] flat_board) throws InterruptedException {
        Soldiers[][] board = new Soldiers[this.size][this.size];

        Integer prev_points = null;
        int axisX = 0;
        int axisY = 0;

        for (Soldiers soldier : flat_board) {
            int current_points = soldier.getPoints();

            if (prev_points != null && current_points != prev_points && axisY != 0) {
                axisX++;
                axisY = 0;
            }

            if (axisX >= size)
                throw new IllegalArgumentException("Too many soldiers to fit in board of size " + size + "x" + size);

            board[axisX][axisY] = soldier;
            axisY++;

            if (axisY == size) {
                axisX++;
                axisY = 0;
            }

            prev_points = current_points;
            System.out.println("Setting the soldiers on the battlefield...");
            printStep(board);
        }


        return board;
    }


    /**
     * Abstract method that sorts a 2D {@link Soldiers} board according to
     * the algorithm's specific logic.
     *
     * @param board the battlefield board to sort
     * @return the sorted board
     * @throws InterruptedException if printing is interrupted
     */
    public abstract Soldiers[][] sort(Soldiers[][] board) throws InterruptedException;

    /**
     * Prints the current step of a 2D soldiers board using {@link ArrayTools}.
     *
     * @param board the 2D soldiers board to print
     * @throws InterruptedException if printing is interrupted
     */
    public void printStep(Soldiers[][] board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        System.out.println("────┐");
        this.array_tools.arrayPrint(board, "    │ ", true);
        System.out.println();
        this.step++;
    }

    /**
     * Prints the current step of a 1D soldiers array using {@link ArrayTools}.
     *
     * @param flat_board the 1D array of soldiers to print
     * @throws InterruptedException if printing is interrupted
     */
    public void printStep(Soldiers[] flat_board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        this.array_tools.arrayPrint(flat_board, "Sorting:", true);
        System.out.println();
        this.step++;
    }
}
