import javafx.application.Application; 
import javafx.scene.Scene;
import javafx.scene.layout.Pane; 
import javafx.scene.paint.Color; 
import javafx.scene.shape.Circle; 
import javafx.stage.Stage;

public class ChangeColorUsingMouse extends Application{
    public void start(Stage primaryStage){
        Circle circle = new Circle(150, 100, 50);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);

        circle.setOnMousePressed(e -> circle.setFill(Color.BLACK));

        circle.setOnMouseReleased(e-> circle.setFill(Color.WHITE));

        Pane pane = new Pane(circle);

        Scene scene = new Scene(pane, 300, 200);
        primaryStage.setTitle("Change Circle Color with Mouse");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args)  {
        launch(args);
    }
}
