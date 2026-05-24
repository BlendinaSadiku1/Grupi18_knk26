module app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires org.xerial.sqlitejdbc;
    requires org.slf4j;
    requires app;

    opens app to javafx.fxml;
   opens app.controllers to javafx.fxml;
 // opens app.controllers.admin to javafx.fxml;
    opens app.models to javafx.base;
    opens app.dto to javafx.base;

    exports app;
   exports app.controllers;
  //exports app.controllers.admin;
    exports app.models;
    exports app.dto;
    exports app.mappers;
    exports app.repository;
  exports app.services;
    exports app.utils;
    exports app.exceptions;
    exports app.enums;
}