package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class BubbleSortAlgorithm extends SortingAlgorithm {
    @Override
    public Soldiers[][] sort(Soldiers[][] board, int size, ListTypes type, long milliseconds) throws InterruptedException {
        Soldiers[] flat_board = flattenBoard(board, size, type, milliseconds);

        int length = flat_board.length;
        for (int i = 0; i < length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (flat_board[j].getPoints() > flat_board[j + 1].getPoints()) {
                    Soldiers temp = flat_board[j];
                    flat_board[j] = flat_board[j + 1];
                    flat_board[j + 1] = temp;
                    swapped = true;

                    super.printStep(flat_board, size, type, milliseconds);
                }
            }
            if (!swapped) break;
        }
        return desFlattenBoard(flat_board, board.length, type, milliseconds);
    }

    @Override
    public String toString() {
        return "Bubble Sort Algorithm";
    }
}
