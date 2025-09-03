package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.Orientations;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class Rotator {
    private final SortingAlgorithm algorithm;
    private int COLLAPSE;

    public Rotator(SortingAlgorithm algorithm) {
        this.algorithm = algorithm;
        this.COLLAPSE = 0;
    }

    public Soldiers[][] rotateTo(Orientations orientation, Soldiers[][] board) throws InterruptedException {
        int times = getRotationCount(orientation);
        board = rotate(board, times);
        board = collapseBoard(board, orientation);
        return board;
    }

    private static int getRotationCount(Orientations orientation) {
        return switch (orientation) {
            case TO_WEST -> 1;
            case TO_NORTH -> 2;
            case TO_EAST -> 3;
            default -> 0;
        };
    }

    private Soldiers[][] rotate(Soldiers[][] board, int times) throws InterruptedException {
        for (int time = 0; time < times; time++) {
            board = rotateToRight(board);
            System.out.println("Rotating array...");
            this.algorithm.printStep(board);
        }
        return board;
    }

    private static Soldiers[][] rotateToRight(Soldiers[][] board) {
        int size = board.length;
        Soldiers[][] rotated = new Soldiers[size][size];

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                rotated[col][size - 1 - row] = board[row][col];
            }
        }

        return rotated;
    }

    private Soldiers[][] collapseLeft(Soldiers[][] board) throws InterruptedException {
        int size = board.length;
        Soldiers[][] result = new Soldiers[size][size];

        for (int row = 0; row < size; row++) {
            int cop = 0;
            for (int col = 0; col < size; col++) {
                if (board[row][col] != null) {
                    result[row][cop++] = board[row][col];
                }
            }
            this.COLLAPSE++;
            System.out.println("Collapsing row: " + COLLAPSE);
            this.algorithm.printStep(result);
        }
        return result;
    }

    private Soldiers[][] collapseDown(Soldiers[][] board) throws InterruptedException {
        int size = board.length;
        Soldiers[][] result = new Soldiers[size][size];

        for (int col = 0; col < size; col++) {
            int copy = size - 1;
            for (int row = size - 1; row >= 0; row--) {
                if (board[row][col] != null) {
                    result[copy--][col] = board[row][col];
                }
            }
            this.COLLAPSE++;
            System.out.println("Collapsing column: " + COLLAPSE);
            this.algorithm.printStep(result);
        }
        return result;
    }

    private Soldiers[][] collapseBoard(Soldiers[][] board, Orientations orientation) throws InterruptedException {
        return switch (orientation) {
            case TO_NORTH -> collapseLeft(board);
            case TO_WEST -> collapseDown(board);
            default -> board;
        };
    }
}
