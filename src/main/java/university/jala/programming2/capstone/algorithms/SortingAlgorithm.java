package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public abstract class SortingAlgorithm {
    private final int size;
    private final ArrayTools array_tools;
    private int step;

    public SortingAlgorithm(int size, ArrayTools array_tools) {
        this.size = size;
        this.array_tools = array_tools;
        this.step = 0;
    }

    public Soldiers[] flattenBoard(Soldiers[][] board) throws InterruptedException {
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

        printStep(flat_board);

        return flat_board;
    }

    public Soldiers[][] desFlattenBoard(Soldiers[] flat_board) throws InterruptedException {
        Soldiers[][] board = new Soldiers[this.size][this.size];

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
            System.out.println("Setting the soldiers on the battlefield...");
            printStep(board);
        }


        return board;
    }

    public abstract Soldiers[][] sort(Soldiers[][] board) throws InterruptedException;

    public void printStep(Soldiers[][] board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        System.out.println("────┐");
        this.array_tools.arrayPrint(board, "    │ ", true);
        System.out.println();
        this.step++;
    }

    public void printStep(Soldiers[] flat_board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        this.array_tools.arrayPrint(flat_board, "Sorting:", true);
        System.out.println();
        this.step++;
    }
}
