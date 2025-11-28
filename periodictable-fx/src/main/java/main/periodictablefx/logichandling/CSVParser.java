package main.periodictablefx.logichandling;

import java.io.File;
import java.util.Scanner;

public class CSVParser {
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir") + "\\periodic-table-data.csv");

        try {
            Scanner sc = new Scanner(new File(System.getProperty("user.dir") + "\\periodic-table-data.csv"));

            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");

                for(String part : parts) {
                    System.out.print(part + ",");
                }
                System.out.println();
            }
        }
        catch(Exception e) {
            System.out.println("Beolvasási hiba");
        }
    }
}
