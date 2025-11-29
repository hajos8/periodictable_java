package main.periodictablefx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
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
    @FXML GridPane periodicGrid;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //System.out.println(System.getProperty("user.dir") + "\\periodic-table-data.csv");
        ArrayList<Element> elements = CSVParser.Parse(System.getProperty("user.dir") + "\\periodic-table-data.csv");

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

            if(i == 0) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, 0, 0);
            }
            else if(i == 1) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, 17, 0);
            }
            else if(i == 2 || i == 3) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, i - 2, 1);
            }
            else if(4 <= i && i <= 9) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, 8 + i, 1);
            }
            else if(i == 10 || i == 11) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, i-10, 2);
            }
            else if(12 <= i && i <= 17) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, i, 2);
            }
            else if(18 <= i && i <= 55) {
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, symbolLabel, nameLabel);
                periodicGrid.add(stackPane, (i-1) % 17, (i-18) / 18 + 3);

                System.out.println(element.getName() + " at " + ((i-1) % 18) + ", " + ((i-18) / 18 + 3));
            }
            else{
                break;
            }
        }
    }
}
