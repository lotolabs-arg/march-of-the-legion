package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;

public abstract class SortingAlgorithm implements Sorter {

    @Override
    public Soldiers[] flattenBoard(Soldiers[][] board) {
        int soldiers = 0;
        for (Soldiers[] row : board) {
            for (Soldiers s : row) {
                if (s != null) soldiers++;
            }
        }

        Soldiers[] flat_board = new Soldiers[soldiers];
        int index = 0;
        for (Soldiers[] row : board) {
            for (Soldiers s : row) {
                if (s != null) {
                    flat_board[index] = s;

                    index++;
                }
            }
        }

        return flat_board;
    }

    @Override
    public Soldiers[][] desFlattenBoard(Soldiers[] flat_board, int size) {
        Soldiers[][] board = new Soldiers[size][size];

        Integer prev_points = null;
        int axisX = 0;
        int axisY = 0;

        for (Soldiers soldier : flat_board) {
            int current_points = soldier.getPoints();

            if (prev_points != null && current_points != prev_points && axisY != 0) {
                axisX++;
                axisY = 0;
            }

            if (axisX >= size)
                throw new IllegalArgumentException("Too many soldiers to fit in board of size " + size + "x" + size);

            board[axisX][axisY] = soldier;
            axisY++;

            if (axisY == size) {
                axisX++;
                axisY = 0;
            }

            prev_points = current_points;
        }

        return board;
    }

    @Override
    public abstract Soldiers[][] sort(Soldiers[][] board);
}
