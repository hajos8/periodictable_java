package main.periodictablefx;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Popup;
import main.periodictablefx.logichandling.CSVParser;
import main.periodictablefx.logichandling.Element;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import static javafx.geometry.Pos.*;

public class PeriodicTableController implements Initializable {
    public static boolean isRunningTest = false;

    public static ArrayList<Element> elements = new ArrayList<>();

    @FXML TextField searchField;
    @FXML GridPane periodicGrid;
    @FXML ComboBox<String> filterComboBox;

    @FXML
    public void showElementDetails(Event event) {
        StackPane element = (StackPane) event.getSource();
        Label symbolLabel = (Label) element.getChildren().get(1);
        String symbol = symbolLabel.getText();

        for(Element e : elements){
            if(e.getSymbol().equals(symbol)){
                //create popup with element details
                Popup popup = new Popup();
                VBox contentBox = new VBox();
                contentBox.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-padding: 12; -fx-background-radius: 6; -fx-border-radius: 6;");

                Label detailsLabel = new Label();
                detailsLabel.setStyle("-fx-padding: 10; -fx-font-size: 20px; -fx-font-weight: bold;");
                detailsLabel.setText("Details of " + e.getName() + " (" + e.getSymbol() + ")");

                HBox contentHBox = new HBox();
                contentHBox.setAlignment(CENTER);

                VBox leftBox = new VBox();
                VBox rightBox = new VBox();

                leftBox.setAlignment(CENTER_RIGHT);
                rightBox.setAlignment(CENTER_LEFT);

                if(e.getAtomicNumber() != 0) {
                    leftBox.getChildren().add(new Label("Atomic Number: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getAtomicNumber())));
                }
                if(e.getAtomicMass() != null) {
                    leftBox.getChildren().add(new Label("Atomic Mass: "));
                    rightBox.getChildren().add(new Label(e.getAtomicMass()));
                }
                if(e.getElectronicConfiguration() != null) {
                    leftBox.getChildren().add(new Label("Electronic Configuration: "));
                    rightBox.getChildren().add(new Label(e.getElectronicConfiguration()));
                }
                if(e.getElectronegativity() != null) {
                    leftBox.getChildren().add(new Label("Electronegativity: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getElectronegativity())));
                }
                if(e.getAtomicRadius() != null) {
                    leftBox.getChildren().add(new Label("Atomic Radius: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getAtomicRadius())));
                }
                if(e.getIonizationEnergy() != null) {
                    leftBox.getChildren().add(new Label("Ionization Energy: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getIonizationEnergy())));
                }
                if(e.getElectronAffinity() != null) {
                    leftBox.getChildren().add(new Label("Electron Affinity: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getElectronAffinity())));
                }
                if(e.getStandardState() != null) {
                    leftBox.getChildren().add(new Label("Standard State: "));
                    rightBox.getChildren().add(new Label(e.getStandardState()));
                }
                if(e.getBondingType() != null) {
                    leftBox.getChildren().add(new Label("Bonding Type: "));
                    rightBox.getChildren().add(new Label(e.getBondingType()));
                }
                if(e.getGroupBlock() != null) {
                    leftBox.getChildren().add(new Label("Group Block: "));
                    rightBox.getChildren().add(new Label(e.getGroupBlock()));
                }
                if(e.getDensity() != null) {
                    leftBox.getChildren().add(new Label("Density: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getDensity())));
                }
                if(e.getMeltingPoint() != null) {
                    leftBox.getChildren().add(new Label("Melting Point: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getMeltingPoint())));
                }
                if(e.getBoilingPoint() != null) {
                    leftBox.getChildren().add(new Label("Boiling Point: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getBoilingPoint())));
                }
                if(e.getVanDelWaalsRadius() != null) {
                    leftBox.getChildren().add(new Label("Van der Waals Radius: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getVanDelWaalsRadius())));
                }
                if(e.getYearDiscovered() != null) {
                    leftBox.getChildren().add(new Label("Year Discovered: "));
                    rightBox.getChildren().add(new Label(String.valueOf(e.getYearDiscovered())));
                }
                if(e.getOxidationStates() != null) {
                    leftBox.getChildren().add(new Label("Oxidation States: "));
                    StringBuilder oxStates = new StringBuilder();
                    for (int state : e.getOxidationStates()) {
                        oxStates.append(state).append(" ");
                    }
                    rightBox.getChildren().add(new Label(oxStates.toString().trim()));
                }


                contentHBox.getChildren().addAll(leftBox, rightBox);
                contentBox.getChildren().addAll(detailsLabel, contentHBox);

                popup.getContent().addAll(contentBox);
                popup.setWidth(300);
                popup.setHeight(300);
                popup.setAutoHide(true);
                popup.show(element.getScene().getWindow());
                break;
            }
        }
    }

    @FXML
    public void handleSearch(){
        String query = searchField.getText().trim().toLowerCase();

        if(query.isEmpty()){
            for (int i = 0; i < periodicGrid.getChildren().size(); i++) {
                StackPane stackPane = (StackPane) periodicGrid.getChildren().get(i);
                stackPane.setStyle("");
            }
            return;
        }

        int foundCount = 0;

        for (int i = 0; i < periodicGrid.getChildren().size(); i++) {
            StackPane stackPane = (StackPane) periodicGrid.getChildren().get(i);
            Label symbolLabel = (Label) stackPane.getChildren().get(1);
            Label nameLabel = (Label) stackPane.getChildren().get(2);

            String symbol = symbolLabel.getText().toLowerCase();
            String name = nameLabel.getText().toLowerCase();

            if(symbol.contains(query) || name.contains(query)){
                foundCount++;
                stackPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 3;");
            }
            else{
                stackPane.setStyle("");
            }
        }

        if(foundCount == 0){
            //alert user that no elements were found

            Popup popup = new Popup();
            Label messageLabel = new Label("No elements found for \"" + query + "\"");
            messageLabel.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-padding: 10;");
            popup.getContent().add(messageLabel);
            popup.setAutoHide(true);
            popup.show(searchField.getScene().getWindow());
        }
    }

    @FXML
    public void handleFilter(){
        String selectedGroup = filterComboBox.getValue();

        for (int i = 0; i < periodicGrid.getChildren().size(); i++) {
            StackPane stackPane = (StackPane) periodicGrid.getChildren().get(i);
            Label atomicNumberLabel = (Label) stackPane.getChildren().get(3);

            Element element = elements.get(Integer.parseInt(atomicNumberLabel.getText()) - 1);

            if(element != null){
                if(selectedGroup.equals("All") || element.getGroupBlock().equals(selectedGroup)){
                    stackPane.setVisible(true);
                }
                else{
                    stackPane.setVisible(false);
                }
            }
        }
    }

    @FXML
    public void showTable(){
        for (int i = 0; i < elements.size(); i++) {
            Element element = elements.get(i);

            Rectangle rectangle = new Rectangle();

            rectangle.setStroke(Paint.valueOf("BLACK"));
            rectangle.setStroke(Paint.valueOf("WHITE"));
            rectangle.setArcWidth(8.0);
            rectangle.setArcHeight(8.0);
            rectangle.setWidth(60);
            rectangle.setHeight(50);

            try{
                rectangle.setFill(Paint.valueOf(element.getCpkHexColor()));
            }
            catch(Exception e){
                rectangle.setFill(Paint.valueOf("#FFFFFF"));
            }

            Label symbolLabel = new Label();

            symbolLabel.setText(element.getSymbol());
            symbolLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black; -fx-font-size: 16px;");
            symbolLabel.setTranslateY(-12.0);

            Label nameLabel = new Label();

            nameLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: black;");
            nameLabel.setText(element.getName());

            Label atomicNumberLabel = new Label();
            atomicNumberLabel.setStyle("-fx-font-size: 8px; -fx-text-fill: black; -fx-font-weight: bold;");
            atomicNumberLabel.setText(String.valueOf(element.getAtomicNumber()));
            atomicNumberLabel.setTranslateY(18.0);

            StackPane stackPane = new StackPane();
            stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel, atomicNumberLabel);

            // Click event to show element details
            stackPane.setOnMouseClicked(this::showElementDetails);

            if(i == 0) {
                periodicGrid.add(stackPane, 0, 0);
            }
            else if(i == 1) {
                periodicGrid.add(stackPane, 17, 0);
            }
            else if(i == 2 || i == 3) {
                periodicGrid.add(stackPane, i - 2, 1);
            }
            else if(4 <= i && i <= 9) {
                periodicGrid.add(stackPane, 8 + i, 1);
            }
            else if(i == 10 || i == 11) {
                periodicGrid.add(stackPane, i-10, 2);
            }
            else if(12 <= i && i <= 17) {
                periodicGrid.add(stackPane, i, 2);
            }
            else if(18 <= i && i <= 55) {
                periodicGrid.add(stackPane, i % 18, (i - 18) / 18 + 3);
            }
            else if(56 <= i && i <= 70) {
                periodicGrid.add(stackPane, (i - 56) + 2, 7);
            }
            else if(71 <= i && i <= 85) {
                periodicGrid.add(stackPane, (i - 71) % 18 + 3, 5);
            }
            else if(i == 86 || i == 87) {
                periodicGrid.add(stackPane, i - 86, 6);
            }
            else if(88 <= i && i <= 102) {
                periodicGrid.add(stackPane, (i - 88) + 2, 8);
            }
            else{
                periodicGrid.add(stackPane, (i - 103) % 18 + 3, 6);
            }
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //System.out.println(System.getProperty("user.dir") + "\\periodic-table-data.csv");
        elements = CSVParser.Parse(System.getProperty("user.dir") + "\\periodic-table-data.csv");
        showTable();

        filterComboBox.getItems().add("All");
        filterComboBox.setValue("All");
        for(Element e : elements){
            if(!filterComboBox.getItems().contains(e.getGroupBlock())){
                filterComboBox.getItems().add(e.getGroupBlock());
            }
        }

    }
}
