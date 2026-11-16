module pl.janzwolinski.sortview {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens pl.janzwolinski.sortview to javafx.fxml;
    exports pl.janzwolinski.sortview;
}