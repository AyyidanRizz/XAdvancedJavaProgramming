package homeworkChapter15;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class homework15_3 extends Application{
    @Override
    public void start(Stage primaryStage) {
        BallPane ballPane = new BallPane();

        Button btLeft = new Button("Left");
        Button btRight = new Button("Right");
        Button btUp = new Button("Up");
        Button btDown = new Button("Down");

        btLeft.setOnAction(e -> ballPane.moveLeft());
        btRight.setOnAction(e -> ballPane.moveRight());
        btUp.setOnAction(e -> ballPane.moveUp());
        btDown.setOnAction(e -> ballPane.moveDown());

        HBox controlBox = new HBox(10, btLeft, btRight, btUp, btDown);
        controlBox.setAlignment(Pos.CENTER);
        controlBox.setPadding(new Insets(10));

        BorderPane pane = new BorderPane();
        pane.setCenter(ballPane);
        pane.setBottom(controlBox);

        Scene scene = new Scene(pane, 300, 200);
        primaryStage.setTitle("Exercise15_03");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    static class BallPane extends Pane {
        private double radius = 20;
        private double x = 60, y = 60;
        private double step = 10;
        private Circle circle = new Circle(x, y, radius);

        public BallPane() {
            circle.setFill(Color.WHITE);
            circle.setStroke(Color.BLACK);
            getChildren().add(circle);
        }

        public void moveLeft() {
            if (x - step >= radius) {
                x -= step;
                circle.setCenterX(x);
            }
        }

        public void moveRight() {
            if (x + step <= getWidth() - radius) {
                x += step;
                circle.setCenterX(x);
            }
        }

        public void moveUp() {
            if (y - step >= radius) {
                y -= step;
                circle.setCenterY(y);
            }
        }

        public void moveDown() {
            if (y + step <= getHeight() - radius) {
                y += step;
                circle.setCenterY(y);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
