package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.Orientations;
import university.jala.programming2.capstone.soldiers.Soldiers;


/**
 * Rotates and collapses a 2D {@link Soldiers} board according to a specified {@link Orientations}.
 * This class allows rotating a battlefield, represented by a 2D array of {@link Soldiers},
 * to a given orientation (North, South, East, West) and collapsing the soldiers
 * toward a specific direction after rotation. It also prints each rotation and collapse step
 * using a provided {@link SortingAlgorithm} instance.
 */
public class Rotator {
    private final SortingAlgorithm algorithm;
    private int COLLAPSE;

    public Rotator(SortingAlgorithm algorithm) {
        this.algorithm = algorithm;
        this.COLLAPSE = 0;
    }

    /**
     * Rotates and collapses the board to match the specified orientation.
     *
     * @param orientation the desired orientation
     * @param board       the 2D array of soldiers to rotate
     * @return the rotated and collapsed 2D array of soldiers
     * @throws InterruptedException if printing steps is interrupted
     */
    public Soldiers[][] rotateTo(Orientations orientation, Soldiers[][] board) throws InterruptedException {
        int times = getRotationCount(orientation);
        board = rotate(board, times);
        board = collapseBoard(board, orientation);
        return board;
    }

    /**
     * Determines the number of 90° rotations required for the given orientation.
     *
     * @param orientation the target orientation
     * @return the number of rotations (0-3)
     */
    private static int getRotationCount(Orientations orientation) {
        return switch (orientation) {
            case TO_WEST -> 1;
            case TO_NORTH -> 2;
            case TO_EAST -> 3;
            default -> 0;
        };
    }


    /**
     * Rotates the board the specified number of times to the right.
     *
     * @param board the board to rotate
     * @param times the number of 90° rotations
     * @return the rotated board
     * @throws InterruptedException if printing steps is interrupted
     */
    private Soldiers[][] rotate(Soldiers[][] board, int times) throws InterruptedException {
        for (int time = 0; time < times; time++) {
            board = rotateToRight(board);
            System.out.println("Rotating array...");
            this.algorithm.printStep(board);
        }
        return board;
    }

    /**
     * Performs a single 90° clockwise rotation of the board.
     *
     * @param board the board to rotate
     * @return the rotated board
     */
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

    /**
     * Collapses the board's rows to the left, removing empty spaces.
     *
     * @param board the board to collapse
     * @return the collapsed board
     * @throws InterruptedException if printing steps is interrupted
     */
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

    /**
     * Collapses the board's columns downward, removing empty spaces.
     *
     * @param board the board to collapse
     * @return the collapsed board
     * @throws InterruptedException if printing steps is interrupted
     */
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

    /**
     * Collapses the board according to the orientation after rotation.
     *
     * @param board       the board to collapse
     * @param orientation the orientation to apply collapse rules
     * @return the collapsed board
     * @throws InterruptedException if printing steps is interrupted
     */
    private Soldiers[][] collapseBoard(Soldiers[][] board, Orientations orientation) throws InterruptedException {
        return switch (orientation) {
            case TO_NORTH -> collapseLeft(board);
            case TO_WEST -> collapseDown(board);
            default -> board;
        };
    }
}
