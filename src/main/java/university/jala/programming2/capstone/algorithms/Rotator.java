package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.Orientations;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class Rotator {
    public static Soldiers[][] rotateTo(Orientations orientation, Soldiers[][] board) {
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

    private static Soldiers[][] rotate(Soldiers[][] board, int times) {
        for (int time = 0; time < times; time++) {
            board = rotateToRight(board);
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

    private static Soldiers[][] collapseLeft(Soldiers[][] board) {
        int size = board.length;
        Soldiers[][] result = new Soldiers[size][size];

        for (int row = 0; row < size; row++) {
            int cop = 0;
            for (int col = 0; col < size; col++) {
                if (board[row][col] != null) {
                    result[row][cop++] = board[row][col];
                }
            }
        }
        return result;
    }

    private static Soldiers[][] collapseDown(Soldiers[][] board) {
        int size = board.length;
        Soldiers[][] result = new Soldiers[size][size];

        for (int col = 0; col < size; col++) {
            int copy = size - 1;
            for (int row = size - 1; row >= 0; row--) {
                if (board[row][col] != null) {
                    result[copy--][col] = board[row][col];
                }
            }
        }
        return result;
    }

    private static Soldiers[][] collapseBoard(Soldiers[][] board, Orientations orientation) {
        return switch (orientation) {
            case TO_NORTH -> collapseLeft(board);
            case TO_WEST -> collapseDown(board);
            default -> board;
        };
    }
}
