package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class SelectionSortAlgorithm extends SortingAlgorithm {
    /**
     * Implementation of the "Selection sort" sorting algorithm, from the {@link Sorter}
     * interface, inherited from the parent class {@link SortingAlgorithm} for
     * sorting algorithms.
     *
     * @param board the soldier's board to sort
     * @return the sorted soldier's board
     */
    @Override
    public Soldiers[][] sort(Soldiers[][] board, int size, ListTypes type, long milliseconds) throws InterruptedException {
        Soldiers[] flat_board = flattenBoard(board, size, type, milliseconds);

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
        }

        return desFlattenBoard(flat_board, board.length, type, milliseconds);
    }

    @Override
    public String toString() {
        return "Selection Sort Algorithm";
    }
}
