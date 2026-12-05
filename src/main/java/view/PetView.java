package view;

import controller.PetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PetView extends Application {
    private static final int PET_SIZE = 48;

    private Canvas canvas;
    private GraphicsContext gc;
    private Image petImage;
    private PetController controller;

    @Override
    public void start(Stage stage) {
        controller = new PetController(this);
        canvas = new Canvas(500, 400);
        gc = canvas.getGraphicsContext2D();
        petImage = new Image(getClass().getResourceAsStream("/pet.png"));

        canvas.setOnMouseMoved(event -> {
            controller.setTarget(event.getX(), event.getY());
        });
        canvas.setOnMouseExited(event -> controller.stopMoving());

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 500, 400);
        stage.setTitle("Virtual Pet");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        updateCanvas(controller.getPetX(), controller.getPetY());
        controller.startUpdates();
    }

    public void updateCanvas(double x, double y) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.drawImage(petImage, x - PET_SIZE / 2.0, y - PET_SIZE / 2.0,
                PET_SIZE, PET_SIZE);
    }

    @Override
    public void stop() {
        controller.stopUpdates();
    }
}
