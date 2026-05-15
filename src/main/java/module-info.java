module com.example.grupi18_knk26 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.grupi18_knk26 to javafx.fxml;
    exports com.example.grupi18_knk26;

    exports app.repository;

}