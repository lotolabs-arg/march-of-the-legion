package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;

public class InsertionSortAlgorithm extends SortingAlgorithm {
    @Override
    public Soldiers[][] sort(Soldiers[][] board) {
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
        }

        return desFlattenBoard(flat_board, board.length);
    }

    @Override
    public String toString() {
        return "Insertion Sort Algorithm";
    }
}
