/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_02;

import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 *
 * @author 6317924
 */
public class Lab_02 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start (Stage primaryStage) {
        BorderPane root = new BorderPane();
        
        Label lblTop = new Label("Random game");
        root.setTop(lblTop);
        
        Label lblBottom = new Label("Waiting...");
        root.setBottom(lblBottom);
        
        Label lblImage = new Label();
        StackPane middle = new StackPane(lblImage);
        root.setCenter(middle);
        
        Random random = new Random();
        int rdmNum = random.nextInt(100, 121);
        
       
        Scene scene = new Scene(root, 250, 300);
        primaryStage.setTitle("Java Games");
        primaryStage.setScene(scene);
        primaryStage.show();
 
 }
    
    
    
}
