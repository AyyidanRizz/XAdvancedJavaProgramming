package homeworkChapter14;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class homework14_6 extends Application{
    @Override
    public void start(Stage primaryStage) {
        GridPane pane = new GridPane();
        
        int rows = 8;
        int cols = 8;
        double cellSize = 40; // Ukuran tiap kotak dalam pixel

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Rectangle square = new Rectangle(cellSize, cellSize);
                
                // Jika (row + col) genap maka putih, jika ganjil maka hitam
                if ((row + col) % 2 == 0) {
                    square.setFill(Color.WHITE);
                } else {
                    square.setFill(Color.BLACK);
                }
                
                pane.add(square, col, row);
            }
        }

        Scene scene = new Scene(pane, cols * cellSize, rows * cellSize);
        primaryStage.setTitle("Exercise14_06");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
