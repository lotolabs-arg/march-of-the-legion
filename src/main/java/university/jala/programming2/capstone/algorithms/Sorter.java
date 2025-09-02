package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;


public interface Sorter {
    Soldiers[][] sort(Soldiers[][] board, int size, ListTypes type, long milliseconds) throws InterruptedException;

    Soldiers[] flattenBoard(Soldiers[][] board, int size, ListTypes type, long milliseconds) throws InterruptedException;

    Soldiers[][] desFlattenBoard(Soldiers[] flat_board, int size, ListTypes type, long milliseconds) throws InterruptedException;
}
