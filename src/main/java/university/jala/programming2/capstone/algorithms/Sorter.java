package university.jala.programming2.capstone.algorithms;

import university.jala.programming2.capstone.soldiers.Soldiers;


public interface Sorter {
    Soldiers[][] sort(Soldiers[][] board);

    Soldiers[] flattenBoard(Soldiers[][] board);

    Soldiers[][] desFlattenBoard(Soldiers[] flat_board, int size);
}
