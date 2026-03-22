import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class Controller {

    @FXML
    private Pane pane;
    //Size of the scene
    private double size = 800;

    @FXML
    public void initialize() {

        for (int i = 25; i > 0; i--) {
            Circle aCircle = new Circle();
            aCircle.setCenterX(400);
            aCircle.setCenterY(400);
            aCircle.setRadius(i*5);
            aCircle.setFill(Color.BLACK);
            aCircle.setStroke(Color.CYAN);
            aCircle.setStrokeWidth(1);

            ScaleTransition wobble = new ScaleTransition(Duration.seconds(1), aCircle);
            wobble.setFromX(1);
            wobble.setFromY(2);
            wobble.setToX(2);
            wobble.setToY(1);
            wobble.setAutoReverse(true);
            wobble.setCycleCount(Animation.INDEFINITE);
            wobble.playFrom(Duration.seconds((double) i /2));

            FillTransition phase = new FillTransition(Duration.seconds(1), aCircle, Color.CYAN, Color.RED);
            phase.setAutoReverse(true);
            phase.setCycleCount(Animation.INDEFINITE);

            pane.getChildren().addAll(aCircle);
        }
    }


}
