package main.periodictablefx.logichandling;

public class Element {
    int atomicNumber;
    String symbol;
    String name;
    String atomicMass;
    String cpkHexColor;
    String electronicConfiguration;
    Double electronegativity;
    Integer atomicRadius;
    String ionRadius;
    Integer vanDelWaalsRadius;
    Integer ionizationEnergy;
    Integer electronAffinity;
    int[] oxidationStates;
    String standardState;
    String bondingType;
    Integer meltingPoint;
    Integer boilingPoint;
    Double density;
    String groupBlock;
    String yearDiscovered;

    public void setVanDelWaalsRadius(Integer vanDelWaalsRadius) {
        this.vanDelWaalsRadius = vanDelWaalsRadius;
    }

    public void setIonRadius(String ionRadius) {
        this.ionRadius = ionRadius;
    }

    public void setIonizationEnergy(Integer ionizationEnergy) {
        this.ionizationEnergy = ionizationEnergy;
    }

    public void setElectronicConfiguration(String electronicConfiguration) {
        this.electronicConfiguration = electronicConfiguration;
    }

    public void setElectronegativity(Double electronegativity) {
        this.electronegativity = electronegativity;
    }

    public void setCpkHexColor(String cpkHexColor) {
        this.cpkHexColor = cpkHexColor;
    }

    public void setAtomicRadius(Integer atomicRadius) {
        this.atomicRadius = atomicRadius;
    }

    public void setElectronAffinity(Integer electronAffinity) {
        this.electronAffinity = electronAffinity;
    }

    public void setAtomicNumber(int atomicNumber) {
        this.atomicNumber = atomicNumber;
    }

    public void setAtomicMass(String atomicMass) {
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

    public void setBoilingPoint(Integer boilingPoint) {
        this.boilingPoint = boilingPoint;
    }

    public void setStandardState(String standardState) {
        this.standardState = standardState;
    }

    public void setBondingType(String bondingType) {
        this.bondingType = bondingType;
    }

    public void setDensity(Double density) {
        this.density = density;
    }

    public void setGroupBlock(String groupBlock) {
        this.groupBlock = groupBlock;
    }

    public void setMeltingPoint(Integer meltingPoint) {
        this.meltingPoint = meltingPoint;
    }

    public void setYearDiscovered(String yearDiscovered) {
        this.yearDiscovered = yearDiscovered;
    }


    public int[] getOxidationStates() {
        return oxidationStates;
    }

    public Integer getBoilingPoint() {
        return boilingPoint;
    }

    public Integer getVanDelWaalsRadius() {
        return vanDelWaalsRadius;
    }

    public Integer getMeltingPoint() {
        return meltingPoint;
    }

    public String getElectronicConfiguration() {
        return electronicConfiguration;
    }

    public Integer getIonizationEnergy() {
        return ionizationEnergy;
    }

    public Integer getElectronAffinity() {
        return electronAffinity;
    }

    public Integer getAtomicRadius() {
        return atomicRadius;
    }

    public int getAtomicNumber() {
        return atomicNumber;
    }

    public Double getElectronegativity() {
        return electronegativity;
    }

    public String getAtomicMass() {
        return atomicMass;
    }

    public String getName() {
        return name;
    }

    public Double getDensity() {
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
