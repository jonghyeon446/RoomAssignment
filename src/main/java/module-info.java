module com.example.firstjavafxprogram {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.firstjavafxprogram to javafx.fxml;
    exports com.example.firstjavafxprogram;
}