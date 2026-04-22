import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import logic.MainController;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/resources/main.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("JavaFX Presentation");
        stage.setScene(scene);

        MainController controller = loader.getController();
        
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case F11:
                    stage.setFullScreen(!stage.isFullScreen());
                    break;
                    
                case LEFT: 
                    controller.prevSlide();
                    break;

                case RIGHT:
                    controller.nextSlide();
                    break;

                case UP:
                    controller.nextSlide();
                    break;
                
                case ESCAPE:
                    stage.close();
                    break;
                default:
                    break;
            }  

        });
        stage.setFullScreenExitHint("");  

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}