package main.periodictablefx;

import main.periodictablefx.logichandling.CSVParser;
import main.periodictablefx.logichandling.Element;
import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class PeriodicTest {
    @Test
    public void ElementTest() {
        Element e = new Element();

        e.setAtomicNumber(1);
        assertEquals(1, e.getAtomicNumber());

        e.setCpkHexColor("#FFFFFF");
        assertEquals("#FFFFFF", e.getCpkHexColor());

        e.setElectronicConfiguration("1s1");
        assertEquals("1s1", e.getElectronicConfiguration());

        e.setElectronegativity(2.20);
        assertEquals(Double.valueOf(2.20), e.getElectronegativity());

        e.setAtomicRadius(53);
        assertEquals(Integer.valueOf(53), e.getAtomicRadius());

        e.setIonRadius("0.25 Å");
        assertEquals("0.25 Å", e.getIonRadius());

        e.setVanDelWaalsRadius(120);
        assertEquals(Integer.valueOf(120), e.getVanDelWaalsRadius());

        e.setIonizationEnergy(1312);
        assertEquals(Integer.valueOf(1312), e.getIonizationEnergy());

        e.setElectronAffinity(72);
        assertEquals(Integer.valueOf(72), e.getElectronAffinity());

        int[] oxidationStates = {1, -1};
        e.setOxidationStates(oxidationStates);
        assertArrayEquals(oxidationStates, e.getOxidationStates());

        e.setStandardState("Gas");
        assertEquals("Gas", e.getStandardState());

        e.setBondingType("Covalent");
        assertEquals("Covalent", e.getBondingType());

        e.setMeltingPoint(14);
        assertEquals(Integer.valueOf(14), e.getMeltingPoint());

        e.setBoilingPoint(20);
        assertEquals(Integer.valueOf(20), e.getBoilingPoint());

        e.setDensity(0.00008988);
        assertEquals(Double.valueOf(0.00008988), e.getDensity());

        e.setGroupBlock("Nonmetal");
        assertEquals("Nonmetal", e.getGroupBlock());

        e.setYearDiscovered("1766");
        assertEquals("1766", e.getYearDiscovered());

        e.setAtomicMass("1.008");
        assertEquals("1.008", e.getAtomicMass());

        e.setSymbol("H");
        assertEquals("H", e.getSymbol());

        e.setName("Hydrogen");
        assertEquals("Hydrogen", e.getName());
    }

    @Test
    public void CSVParserTest() {
        CSVParser.Parse("invalid");
        CSVParser.Parse(System.getProperty("user.dir") + "\\periodic-table-data.csv");
    }
}
