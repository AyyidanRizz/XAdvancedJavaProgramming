package homeworkChapter15;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class homework15_2 extends Application{
    @Override
    public void start(Stage primaryStage) {
        Rectangle rectangle = new Rectangle(80, 40);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.BLACK);

        StackPane centerPane = new StackPane(rectangle);

        Button btRotate = new Button("Rotate");
        btRotate.setOnAction(e -> rectangle.setRotate(rectangle.getRotate() + 15));

        BorderPane pane = new BorderPane();
        pane.setCenter(centerPane);
        pane.setBottom(btRotate);
        BorderPane.setAlignment(btRotate, Pos.CENTER);
        BorderPane.setMargin(btRotate, new Insets(0, 0, 10, 0));

        Scene scene = new Scene(pane, 250, 200);
        primaryStage.setTitle("Homework15_2");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
