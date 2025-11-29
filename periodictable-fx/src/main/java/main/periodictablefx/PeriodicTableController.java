package main.periodictablefx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import main.periodictablefx.logichandling.CSVParser;
import main.periodictablefx.logichandling.Element;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class PeriodicTableController implements Initializable {
    public static ArrayList<Element> elements = new ArrayList<>();

    @FXML TextField searchField;
    @FXML GridPane periodicGrid;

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

    }
}
