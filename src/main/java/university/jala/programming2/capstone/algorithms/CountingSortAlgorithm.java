package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public class CountingSortAlgorithm extends SortingAlgorithm {
    public CountingSortAlgorithm(int size, ArrayTools array_tools) {
        super(size, array_tools);
    }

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
