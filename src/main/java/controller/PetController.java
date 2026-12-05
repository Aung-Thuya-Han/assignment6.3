package controller;

import javafx.application.Platform;
import model.Pet;
import view.PetView;

public class PetController {
    private static final double SPEED = 2;

    private Pet pet;
    private PetView view;
    private double targetX;
    private double targetY;
    private boolean moving;
    private Thread movementThread;

    public PetController(PetView view) {
        this.view = view;
        pet = new Pet(250, 200);
    }

    public void setTarget(double x, double y) {
        targetX = x;
        targetY = y;
        moving = true;
    }

    public void stopMoving() {
        moving = false;
    }

    public void updatePet() {
        if (!moving) {
            return;
        }

        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= SPEED) {
            pet.setPosition(targetX, targetY);
            moving = false;
        } else {
            double newX = pet.getX() + dx / distance * SPEED;
            double newY = pet.getY() + dy / distance * SPEED;
            pet.setPosition(newX, newY);
        }

        view.updateCanvas(pet.getX(), pet.getY());
    }

    public void startUpdates() {
        movementThread = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    Thread.sleep(20);
                    Platform.runLater(() -> updatePet());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        movementThread.start();
    }

    public void stopUpdates() {
        stopMoving();
        movementThread.interrupt();
    }

    public double getPetX() {
        return pet.getX();
    }

    public double getPetY() {
        return pet.getY();
    }
}
