package logic;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Slide7Controller {

    @FXML
    private Label interactiveLabel;

    @FXML
    private void showHello() {
        interactiveLabel.setText("Кнопка нажата: JavaFX обработал событие.");
    }

    @FXML
    private void showFact() {
        interactiveLabel.setText("Интерфейс можно менять без перезагрузки окна.");
    }

    @FXML
    private void resetText() {
        interactiveLabel.setText("Нажмите кнопку, чтобы увидеть обработку события");
    }
}
