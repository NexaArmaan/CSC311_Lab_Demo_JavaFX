module org.example.csc311_lab_demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.csc311_lab_demo to javafx.fxml;
    exports org.example.csc311_lab_demo;
}