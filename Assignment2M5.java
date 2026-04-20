import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ChangeColorOnMouse extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a circle
        Circle circle = new Circle(100, 100, 50);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);

        // Mouse pressed → black
        circle.setOnMousePressed(e -> {
            circle.setFill(Color.BLACK);
        });

        // Mouse released → white
        circle.setOnMouseReleased(e -> {
            circle.setFill(Color.WHITE);
        });

        // Add to pane
        Pane pane = new Pane();
        pane.getChildren().add(circle);

        // Scene
        Scene scene = new Scene(pane, 200, 200);

        primaryStage.setTitle("Change Color with Mouse");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}