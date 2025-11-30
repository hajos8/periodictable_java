module main.periodictablefx {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;


    opens main.periodictablefx to javafx.fxml;
    exports main.periodictablefx;
}