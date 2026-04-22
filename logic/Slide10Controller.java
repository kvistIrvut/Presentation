package logic;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;

public class Slide10Controller {

    @FXML
    private Slider slider;

    @FXML
    private Label valueLabel;

    @FXML
    public void initialize() {
        valueLabel.textProperty().bind(slider.valueProperty().asString("%.0f"));
    }
}
