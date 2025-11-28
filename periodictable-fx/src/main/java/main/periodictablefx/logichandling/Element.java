package main.periodictablefx.logichandling;

public class Element {
    int atomicNumber;
    String symbol;
    String name;
    double atomicMass;
    String cpkHexColor;
    String electronicConfiguration;
    double electronegativity;
    int atomicRadius;
    String ionRadius;
    int vanDelWaalsRadius;
    int ionizationEnergy;
    int electronAffinity;
    int[] oxidationStates;
    String standardState;
    String bondingType;
    int meltingPoint;
    int boilingPoint;
    double density;
    String groupBlock;
    String yearDiscovered;

    public void setVanDelWaalsRadius(int vanDelWaalsRadius) {
        this.vanDelWaalsRadius = vanDelWaalsRadius;
    }

    public void setIonRadius(String ionRadius) {
        this.ionRadius = ionRadius;
    }

    public void setIonizationEnergy(int ionizationEnergy) {
        this.ionizationEnergy = ionizationEnergy;
    }

    public void setElectronicConfiguration(String electronicConfiguration) {
        this.electronicConfiguration = electronicConfiguration;
    }

    public void setElectronegativity(double electronegativity) {
        this.electronegativity = electronegativity;
    }

    public void setCpkHexColor(String cpkHexColor) {
        this.cpkHexColor = cpkHexColor;
    }

    public void setAtomicRadius(int atomicRadius) {
        this.atomicRadius = atomicRadius;
    }

    public void setElectronAffinity(int electronAffinity) {
        this.electronAffinity = electronAffinity;
    }

    public void setAtomicNumber(int atomicNumber) {
        this.atomicNumber = atomicNumber;
    }

    public void setAtomicMass(double atomicMass) {
        this.atomicMass = atomicMass;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOxidationStates(int[] oxidationStates) {
        this.oxidationStates = oxidationStates;
    }

    public void setBoilingPoint(int boilingPoint) {
        this.boilingPoint = boilingPoint;
    }

    public void setStandardState(String standardState) {
        this.standardState = standardState;
    }

    public void setBondingType(String bondingType) {
        this.bondingType = bondingType;
    }

    public void setDensity(double density) {
        this.density = density;
    }

    public void setGroupBlock(String groupBlock) {
        this.groupBlock = groupBlock;
    }

    public void setMeltingPoint(int meltingPoint) {
        this.meltingPoint = meltingPoint;
    }

    public void setYearDiscovered(String yearDiscovered) {
        this.yearDiscovered = yearDiscovered;
    }


    public int[] getOxidationStates() {
        return oxidationStates;
    }

    public int getBoilingPoint() {
        return boilingPoint;
    }

    public int getVanDelWaalsRadius() {
        return vanDelWaalsRadius;
    }

    public int getMeltingPoint() {
        return meltingPoint;
    }

    public String getElectronicConfiguration() {
        return electronicConfiguration;
    }

    public int getIonizationEnergy() {
        return ionizationEnergy;
    }

    public int getElectronAffinity() {
        return electronAffinity;
    }

    public int getAtomicRadius() {
        return atomicRadius;
    }

    public int getAtomicNumber() {
        return atomicNumber;
    }

    public double getElectronegativity() {
        return electronegativity;
    }

    public double getAtomicMass() {
        return atomicMass;
    }

    public String getName() {
        return name;
    }

    public double getDensity() {
        return density;
    }

    public String getBondingType() {
        return bondingType;
    }

    public String getCpkHexColor() {
        return cpkHexColor;
    }

    public String getIonRadius() {
        return ionRadius;
    }

    public String getGroupBlock() {
        return groupBlock;
    }

    public String getStandardState() {
        return standardState;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getYearDiscovered() {
        return yearDiscovered;
    }
}
