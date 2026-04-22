package logic;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML
    private StackPane contentPane;

    @FXML
    private Label slideLabel;
    
    private int currentSlide = 0;

    

    private final String[] slides = {
        "/resources/slide1.fxml",
        "/resources/slide2.fxml",
        "/resources/slide3.fxml",
        "/resources/slide4.fxml",
        "/resources/slide5.fxml",
        "/resources/slide6.fxml",
        "/resources/slide7.fxml",
        "/resources/slide8.fxml",
        "/resources/slide9.fxml",
        "/resources/slide10.fxml",
        "/resources/slide11.fxml",
        "/resources/slide12.fxml",
    };

   
    @FXML
    public void initialize() {
        loadSlide(currentSlide);
    
    }

    private void loadSlide(int index) {
        try {
            Parent slide = FXMLLoader.load(getClass().getResource(slides[index]));
            contentPane.getChildren().setAll(slide);
            slideLabelUpdter();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void slideLabelUpdter() {
        slideLabel.setText((currentSlide + 1) + " / " + slides.length);
    }

    @FXML
    public void nextSlide() {
        if (currentSlide < slides.length - 1) {
            currentSlide++;
            loadSlide(currentSlide);
        }
    }

    @FXML
    public void prevSlide() {
        if (currentSlide > 0) {
            currentSlide--;
            loadSlide(currentSlide);
        }
    }

    

   
}