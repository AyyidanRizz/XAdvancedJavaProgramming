package hellofx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Controller {

    @FXML
    private Label welcomeLabel;

    @FXML
    private void handleButtonClick(ActionEvent event) {
        welcomeLabel.setText("Tombol berhasil diklik!");
    }
}