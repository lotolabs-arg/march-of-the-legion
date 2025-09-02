package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public abstract class SortingAlgorithm implements Sorter {
    private int STEP = 0;

    @Override
    public Soldiers[] flattenBoard(Soldiers[][] board, int size, ListTypes type, long milliseconds) throws InterruptedException {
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

        printStep(flat_board, size, type, milliseconds);

        return flat_board;
    }

    @Override
    public Soldiers[][] desFlattenBoard(Soldiers[] flat_board, int size, ListTypes type, long milliseconds) throws InterruptedException {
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

        printStep(board, type, milliseconds);

        return board;
    }

    @Override
    public abstract Soldiers[][] sort(Soldiers[][] board, int size, ListTypes type, long millisecond) throws InterruptedException;

    public void printStep(Soldiers[][] board, ListTypes type, long millisecond) throws InterruptedException {
        System.out.println("Step: " + this.STEP);
        ArrayTools.arrayPrint(board, type, "");
        waitConsole(millisecond);
        this.STEP++;
    }

    public void printStep(Soldiers[] board, int size, ListTypes type, long millisecond) throws InterruptedException {
        System.out.println("Step: " + this.STEP);
        ArrayTools.arrayPrint(board, type, "Flatten: ");
        waitConsole(millisecond);
        this.STEP++;
    }

    private void waitConsole(long millisecond) throws InterruptedException {
        Thread.sleep(millisecond);
    }
}
