package homeworkChapter14;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class homework14_4 extends Application {
    @Override
    public void start(Stage primaryStage) {
        HBox pane = new HBox(15);
        pane.setAlignment(Pos.CENTER);

        Font font = Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 22);

        for (int i = 0; i < 5; i++) {
            Text text = new Text("Java");
            text.setFont(font);
            
            text.setRotate(90);
            
            Color randomColor = new Color(Math.random(), Math.random(), Math.random(), Math.random());
            text.setFill(randomColor);
            
            pane.getChildren().add(text);
        }

        Scene scene = new Scene(pane, 300, 120);
        primaryStage.setTitle("Homework14_4");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}