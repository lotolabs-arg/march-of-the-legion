package university.jala.programming2.capstone.utils;

import university.jala.programming2.capstone.parameters.ListTypes;
import university.jala.programming2.capstone.soldiers.Soldiers;

public class ArrayPrinter {
    // Método auxiliar para no duplicar lógica
    private static String formatSoldier(Soldiers soldier, ListTypes type) {
        if (soldier == null) {
            return "*";
        }
        return switch (type) {
            case NUMBER_LIST -> String.valueOf(soldier.getPoints());
            case CHARACTER_LIST -> String.valueOf(soldier.getPrintableCharacter());
        };
    }

    // Convierte una fila (1D) en String
    public static String arrayToString(Soldiers[] row, ListTypes type) {
        StringBuilder output = new StringBuilder();
        for (Soldiers soldier : row) {
            output.append(" ").append(String.format("%2s", formatSoldier(soldier, type)));
        }
        return output.toString();
    }

    // Convierte el tablero (2D) en String
    public static String arrayToString(Soldiers[][] board, ListTypes type) {
        StringBuilder output = new StringBuilder();
        for (Soldiers[] row : board) {
            output.append(arrayToString(row, type)).append(System.lineSeparator());
        }
        return output.toString();
    }

    // Imprime una fila con delay (soldado por soldado)
    public static void arrayPrint(Soldiers[] row, ListTypes type, long milliseconds) throws InterruptedException {
        for (Soldiers soldier : row) {
            String printable = " " + String.format("%2s", formatSoldier(soldier, type));
            System.out.print(printable);
            Thread.sleep(milliseconds);
        }
        System.out.println();
    }

    // Imprime todo el tablero con delay (fila por fila)
    public static void arrayPrint(Soldiers[][] board, ListTypes type, long milliseconds) throws InterruptedException {
        for (Soldiers[] row : board) {
            arrayPrint(row, type, milliseconds);
        }
    }
}
