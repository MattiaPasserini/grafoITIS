// Manara Francesco, Passerini Mattia, 4AI

import java.util.NoSuchElementException;
import java.util.Scanner;

public class MyUtility {

    // ********************************************************************
    // ******************* LETTURA STRINGA DA TASTIERA ********************

    // Legge una stringa non vuota
    public static String leggiString(String msg) {
        Scanner scanner = new Scanner(System.in);
        String str = "";
        boolean check;

        do {
            check = true;
            System.out.print(msg);
            try {
                str = scanner.nextLine();
            } catch (NoSuchElementException e) {
                check = false;
            }
            if (!check || str.isEmpty()) {
                System.out.println("Errore: nessun carattere trovato.");
            }
        } while (!check || str.isEmpty());

        return str;
    }

}