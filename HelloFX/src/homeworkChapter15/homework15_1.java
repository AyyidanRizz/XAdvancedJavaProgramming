package homeworkChapter15;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class homework15_1 extends Application {
    private HBox cardBox = new HBox(10);
    private List<String> deck = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Ace", "Jack", "Queen", "King"};
        String[] suits = {"Clover", "Diamond", "Heart", "Spade"};

        for (String rank : ranks) {
            for (String suit : suits) {
                deck.add(rank + suit);
            }
        }

        cardBox.setAlignment(Pos.CENTER);
        cardBox.setPadding(new Insets(10));
        refreshCards();

        Button btRefresh = new Button("Refresh");
        btRefresh.setOnAction(e -> refreshCards());

        HBox bottomBox = new HBox(btRefresh);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(0, 0, 10, 0));

        BorderPane pane = new BorderPane();
        pane.setCenter(cardBox);
        pane.setBottom(bottomBox);

        Scene scene = new Scene(pane, 440, 220);
        primaryStage.setTitle("Homework15_1");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void refreshCards() {
        cardBox.getChildren().clear();
        Collections.shuffle(deck);

        for (int i = 0; i < 4; i++) {
            String baseName = deck.get(i);
            Image image = loadCardImage(baseName);
            ImageView cardView = new ImageView(image);
            cardView.setPreserveRatio(true);
            cardView.setFitHeight(130);
            cardBox.getChildren().add(cardView);
        }
    }

    private Image loadCardImage(String baseName) {
        String[] extensions = {".png"};
        for (String ext : extensions) {
            String path = "/homeworkChapter15/img/" + baseName + ext;
            InputStream is = getClass().getResourceAsStream(path);
            if (is != null) {
                return new Image(is);
            }
        }
        throw new IllegalArgumentException("Image not found: " + baseName);
    }

    public static void main(String[] args) {
        launch(args);
    }
}