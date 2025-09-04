package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Implements the Bubble Sort algorithm for sorting {@link Soldiers} on a battlefield.
 * This class extends {@link SortingAlgorithm} and provides a concrete implementation
 * of the {@link #sort(Soldiers[][])} method using the bubble sort algorithm. Each
 * swap operation triggers a step print using {@link SortingAlgorithm#printStep(Soldiers[])}.
 */
public class BubbleSortAlgorithm extends SortingAlgorithm {
    public BubbleSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

    /**
     * Sorts a 2D {@link Soldiers} board using the Bubble Sort algorithm.
     * The board is first flattened into a 1D array, sorted using bubble sort,
     * printing each step where a swap occurs, and then restored into a 2D board.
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
            boolean swapped = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (flat_board[j].getPoints() > flat_board[j + 1].getPoints()) {
                    Soldiers temp = flat_board[j];
                    flat_board[j] = flat_board[j + 1];
                    flat_board[j + 1] = temp;
                    swapped = true;

                    super.printStep(flat_board);
                }
            }
            if (!swapped) break;
        }
        return desFlattenBoard(flat_board);
    }

    @Override
    public String toString() {
        return "Bubble Sort Algorithm";
    }
}
