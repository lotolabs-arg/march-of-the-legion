package university.jala.programming2.capstone.utils;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class ArrayTools {
    private final ListTypes list_type;
    private final long milliseconds;

    public ArrayTools(ListTypes list_type, long milliseconds) {
        this.list_type = list_type;
        this.milliseconds = milliseconds;
    }

    private String formatSoldier(Soldiers soldier) {
        if (soldier == null) {
            return "*";
        }
        return switch (this.list_type) {
            case NUMBER_LIST -> String.valueOf(soldier.getPoints());
            case CHARACTER_LIST -> String.valueOf(soldier.getPrintableCharacter());
        };
    }

    public void arrayPrint(Soldiers[] row, String prev, boolean wait) throws InterruptedException {
        System.out.print(prev);

        for (Soldiers soldier : row) {
            String printable = " " + String.format("%2s", formatSoldier(soldier));
            System.out.print(printable);
        }
        System.out.println();

        waitConsole(wait);
    }

    public void arrayPrint(Soldiers[][] board, String prev, boolean wait) throws InterruptedException {
        for (Soldiers[] row : board) {
            arrayPrint(row, prev, false);
        }

        waitConsole(wait);
    }

    private void waitConsole(boolean wait) throws InterruptedException {
        if (wait) Thread.sleep(this.milliseconds);
    }
}
