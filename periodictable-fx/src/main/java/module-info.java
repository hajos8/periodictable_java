module main.periodictablefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens main.periodictablefx to javafx.fxml;
    exports main.periodictablefx;
}