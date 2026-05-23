package app;

import app.utils.DatabaseSeeder;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        DatabaseSeeder.initializeDatabase();

        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/views/login.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 720);
        stage.setTitle("Football Results System");
        stage.setMinWidth(1000);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
