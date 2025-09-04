package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

/**
 * Implements the Counting Sort algorithm for sorting {@link Soldiers} on a battlefield.
 * This class extends {@link SortingAlgorithm} and provides a concrete implementation
 * of the {@link #sort(Soldiers[][])} method using the counting sort algorithm.
 * Each placement in the sorted array triggers a step print using
 * {@link SortingAlgorithm#printStep(Soldiers[])}.
 */
public class CountingSortAlgorithm extends SortingAlgorithm {
    public CountingSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

    /**
     * Sorts a 2D {@link Soldiers} board using the Counting Sort algorithm.
     * The board is first flattened into a 1D array, sorted using counting sort,
     * printing each placement step, and then restored into a 2D board.
     *
     * @param board the 2D array of soldiers to sort
     * @return a sorted 2D array of soldiers
     * @throws InterruptedException if printing steps is interrupted
     */
    @Override
    public Soldiers[][] sort(Soldiers[][] board) throws InterruptedException {
        Soldiers[] flat_board = flattenBoard(board);

        int min = 0;
        int max = 0;

        for (Soldiers s : flat_board) {
            int points = s.getPoints();
            if (points < min) min = points;
            if (points > max) max = points;
        }

        int range = max - min + 1;

        int[] count = new int[range];
        for (Soldiers s : flat_board) {
            count[s.getPoints() - min]++;
        }

        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        Soldiers[] to_return = new Soldiers[flat_board.length];
        for (int i = flat_board.length - 1; i >= 0; i--) {
            int points = flat_board[i].getPoints();
            to_return[count[points - min] - 1] = flat_board[i];
            count[points - min]--;
            printStep(to_return);
        }

        return desFlattenBoard(to_return);
    }

    @Override
    public String toString() {
        return "Counting Sort Algorithm";
    }
}
