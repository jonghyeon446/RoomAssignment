package com.example.firstjavafxprogram;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Room Assignment");


        BorderPane borderPane = new BorderPane();


        Label title = new Label("Assign Student to Room");
        borderPane.setTop(title);


        VBox leftBox = new VBox(5);
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        leftBox.getChildren().addAll(nameLabel, nameField);
        borderPane.setLeft(leftBox);


        VBox centerBox = new VBox(5);
        Label roomLabel = new Label("Room:");
        ComboBox<String> roomBox = new ComboBox<>();
        roomBox.getItems().addAll("Room 101", "Room 102", "Room 103");
        centerBox.getChildren().addAll(roomLabel, roomBox);
        borderPane.setCenter(centerBox);


        VBox bottomBox = new VBox(5);
        Button assignButton = new Button("Assign");
        Label resultLabel = new Label();
        assignButton.setOnAction(e -> {
            String name = nameField.getText();
            String room = roomBox.getValue();
            if (name.isEmpty() || room == null) {
                resultLabel.setText("Please enter name and choose a room.");
            } else {
                resultLabel.setText(name + " assigned to " + room);
            }
        });
        bottomBox.getChildren().addAll(assignButton, resultLabel);
        borderPane.setBottom(bottomBox);


        Scene scene = new Scene(borderPane, 350, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) { launch();}
}
