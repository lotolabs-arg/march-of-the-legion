package university.jala.programming2.capstone.algorithmsV2;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.parameters.ParameterProcessor;
import university.jala.programming2.capstone.soldiers.Soldiers;
import university.jala.programming2.capstone.utils.ArrayTools;

public abstract class SortingAlgorithm {
    private final int size;
    private final ListTypes type;
    private final long milliseconds;
    private int step;

    public SortingAlgorithm(int size, ListTypes type, long milliseconds) {
        this.size = size;
        this.type = type;
        this.milliseconds = milliseconds;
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
            System.out.println("Rewriting two-dimensional soldiers array...");
            printStep(board);
        }


        return board;
    }

    public abstract Soldiers[][] sort(Soldiers[][] board) throws InterruptedException;

    public void printStep(Soldiers[][] board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        System.out.println("────┐");
        ArrayTools.arrayPrint(board, type, "    │ ");
        System.out.println();
        waitConsole();
        this.step++;
    }

    public void printStep(Soldiers[] flat_board) throws InterruptedException {
        System.out.println("Step: " + this.step);
        ArrayTools.arrayPrint(flat_board, type, "Flat: ");
        System.out.println("────┐ In a two-dimensional array:");
        ArrayTools.arrayPrint(unFlat(flat_board), type, "    │ ");
        System.out.println();
        waitConsole();
        this.step++;
    }

    private Soldiers[][] unFlat(Soldiers[] unflatten) {
        Soldiers[][] board = new Soldiers[this.size][this.size];

        int soldier = 0;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                if (soldier < unflatten.length) {
                    board[i][j] = unflatten[soldier];
                    soldier++;
                } else {
                    board[i][j] = null;
                }
            }
        }

        return board;
    }

    private void waitConsole() throws InterruptedException {
        Thread.sleep(this.milliseconds);
    }
}
