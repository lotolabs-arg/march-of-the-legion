package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Implements the Insertion Sort algorithm for sorting {@link Soldiers} on a battlefield.
 * This class extends {@link SortingAlgorithm} and provides a concrete implementation
 * of the {@link #sort(Soldiers[][])} method using the insertion sort algorithm.
 * Each insertion step triggers a step print using
 * {@link SortingAlgorithm#printStep(Soldiers[])}.
 */
public class InsertionSortAlgorithm extends SortingAlgorithm {
    public InsertionSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

    /**
     * Sorts a 2D {@link Soldiers} board using the Insertion Sort algorithm.
     * The board is first flattened into a 1D array, sorted using insertion sort,
     * printing each insertion step, and then restored into a 2D board.
     *
     * @param board the 2D array of soldiers to sort
     * @return a sorted 2D array of soldiers
     * @throws InterruptedException if printing steps is interrupted
     */
    @Override
    public Soldiers[][] sort(Soldiers[][] board) throws InterruptedException {
        Soldiers[] flat_board = flattenBoard(board);

        int length = flat_board.length;
        for (int i = 1; i < length; i++) {
            Soldiers key = flat_board[i];
            int j = i - 1;

            while (j >= 0 && flat_board[j].getPoints() > key.getPoints()) {
                flat_board[j + 1] = flat_board[j];
                j--;
            }

            flat_board[j + 1] = key;

            super.printStep(flat_board);
        }

        return desFlattenBoard(flat_board);
    }

    @Override
    public String toString() {
        return "Insertion Sort Algorithm";
    }
}