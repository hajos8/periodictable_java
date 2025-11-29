package main.periodictablefx.logichandling;

import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class CSVParser {
    public static ArrayList<Element> Parse(String path) {
        ArrayList<Element> elements = new ArrayList<>();

        try {
            Scanner sc = new Scanner(new File(path));

            sc.nextLine(); // Skip header line

            while(sc.hasNextLine()) {
                String line = sc.nextLine();

                //parse line

                String[] parts = parseLine(line);

                //System.out.println(parts.length);

                int atomicNumber = Integer.parseInt(parts[0]);
                String symbol = parts[1];
                String name = parts[2];
                String atomicMass = parts[3];
                String cpkHexColor = parts[4];
                String electronicConfiguration = parts[5];
                Double electronegativity = Objects.equals(parts[6], "") ? null : Double.parseDouble(parts[6]);
                Integer atomicRadius = Objects.equals(parts[7], "") ? null : Integer.parseInt(parts[7]);
                String ionRadius = parts[8];
                Integer vanDelWaalsRadius = Objects.equals(parts[9], "") ? null : Integer.parseInt(parts[9]);
                Integer ionizationEnergy = Objects.equals(parts[10], "") ? null : Integer.parseInt(parts[10]);
                Integer electronAffinity = Objects.equals(parts[11], "") ? null : Integer.parseInt(parts[11]);
                int[] oxidationStates = new int[parts[12].split(" ").length];
                String standardState = parts[13];
                String bondingType = parts[14];
                Integer meltingPoint = Objects.equals(parts[15], "") ? null : Integer.parseInt(parts[15]);
                Integer boilingPoint = Objects.equals(parts[16], "") ? null : Integer.parseInt(parts[16]);
                Double density = Objects.equals(parts[17], "") ? null : Double.parseDouble(parts[17]);
                String groupBlock = parts[18];
                String yearDiscovered = parts[19];

                String[] oxidationParts = parts[12].split(", ");
                for(int i = 0; i < oxidationParts.length && !oxidationParts[0].isEmpty(); i++) {
                    oxidationStates[i] = Integer.parseInt(oxidationParts[i]);
                }

                Element element = new Element();

                element.setAtomicNumber(atomicNumber);
                element.setSymbol(symbol);
                element.setName(name);
                element.setAtomicMass(atomicMass);
                element.setCpkHexColor(cpkHexColor);
                element.setElectronicConfiguration(electronicConfiguration);
                element.setElectronegativity(electronegativity);
                element.setAtomicRadius(atomicRadius);
                element.setIonRadius(ionRadius);
                element.setVanDelWaalsRadius(vanDelWaalsRadius);
                element.setIonizationEnergy(ionizationEnergy);
                element.setElectronAffinity(electronAffinity);
                element.setOxidationStates(oxidationStates);
                element.setStandardState(standardState);
                element.setBondingType(bondingType);
                element.setMeltingPoint(meltingPoint);
                element.setBoilingPoint(boilingPoint);
                element.setDensity(density);
                element.setGroupBlock(groupBlock);
                element.setYearDiscovered(yearDiscovered);

                elements.add(element);
            }

            sc.close();
            //System.out.println(elements.size());
            return elements;
        }
        catch(Exception e) {
            System.out.println("Beolvasási hiba");
            return elements;
        }
    }

    public static String[] parseLine(String line) {
        ArrayList<String> parts = new ArrayList<>();
        StringBuilder currentPart = new StringBuilder();
        boolean inQuotes = false;

        for (char c : line.toCharArray()) {
            if (c == '\"') {
                inQuotes = !inQuotes;
            }
            else if (c == ',' && !inQuotes) {
                parts.add(currentPart.toString());
                currentPart.setLength(0);
            }
            else {
                currentPart.append(c);
            }
        }
        parts.add(currentPart.toString());

        return parts.toArray(new String[0]);
    }
}
