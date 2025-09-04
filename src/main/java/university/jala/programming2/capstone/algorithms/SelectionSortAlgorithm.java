package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public class SelectionSortAlgorithm extends SortingAlgorithm {
    public SelectionSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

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
