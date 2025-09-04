package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Implements the Selection Sort algorithm for sorting {@link Soldiers} on a battlefield.
 * This class extends {@link SortingAlgorithm} and provides a concrete implementation
 * of the {@link #sort(Soldiers[][])} method using the selection sort algorithm.
 * Each selection step triggers a step print using
 * {@link SortingAlgorithm#printStep(Soldiers[])}.
 */
public class SelectionSortAlgorithm extends SortingAlgorithm {
    public SelectionSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

    /**
     * Sorts a 2D {@link Soldiers} board using the Selection Sort algorithm.
     * The board is first flattened into a 1D array, sorted using selection sort,
     * printing each selection step, and then restored into a 2D board.
     *
     * @param board the 2D array of soldiers to sort
     * @return a sorted 2D array of soldiers
     * @throws InterruptedException if printing steps is interrupted
     */
    @Override
    public Soldiers[][] sort(Soldiers[][] board) throws InterruptedException {
        Soldiers[] flat_board = flattenBoard(board);

        int length = flat_board.length;
        for (int i = 0; i < length - 1; i++) {
            int min_index = i;

            for (int j = i + 1; j < length; j++) {
                if (flat_board[j].getPoints() < flat_board[min_index].getPoints()) {
                    min_index = j;
                }
            }

            if (min_index != i) {
                Soldiers temp = flat_board[i];
                flat_board[i] = flat_board[min_index];
                flat_board[min_index] = temp;
            }

            super.printStep(flat_board);
        }

        return desFlattenBoard(flat_board);
    }

    @Override
    public String toString() {
        return "Selection Sort Algorithm";
    }
}
