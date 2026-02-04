package org.example.csc311_lab_demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        //launch();
        NewCLassCSC311 n1 = new NewCLassCSC311();
        NewCLassCSC311 n2 = new NewCLassCSC311();
        n1.x = 10;
        System.out.println(n2.x);
    }
}

class NewCLassCSC311{

    public int x;

    public NewCLassCSC311(){

    }
    public NewCLassCSC311(int a){

    }

}