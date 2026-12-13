package homeworkChapter14;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class homework14_5 extends Application {
    @Override
    public void start(Stage primaryStage) {
        Pane pane = new Pane();
        
        String message = "WELCOME TO JAVA ";
        Font font = Font.font("Times New Roman", FontWeight.BOLD, 28);
        
        double centerX = 160;
        double centerY = 160;
        double radius = 100;

        for (int i = 0; i < message.length(); i++) {
            double angle = i * (2 * Math.PI / message.length());
            
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);
            
            Text letter = new Text(x, y, String.valueOf(message.charAt(i)));
            letter.setFont(font);
            
            letter.setRotate(Math.toDegrees(angle) + 90);
            
            pane.getChildren().add(letter);
        }

        Scene scene = new Scene(pane, 340, 340);
        primaryStage.setTitle("Exercise14_05");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}