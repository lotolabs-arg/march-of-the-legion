package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public class BubbleSortAlgorithm extends SortingAlgorithm {
    public BubbleSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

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
