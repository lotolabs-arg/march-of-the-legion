package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public class InsertionSortAlgorithm extends SortingAlgorithm {
    public InsertionSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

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