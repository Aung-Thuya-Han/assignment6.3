# Assignment 6.3 — A virtual pet

This solution was prepared with Codex assistance. The code has no comments inside it. The explanation is below.

## Assignment answers

1. **Done:** A small cat image (`src/main/resources/pet.png`) is displayed on the canvas.
2. **Done:** When the mouse moves over the canvas, the pet moves towards the cursor.
3. **Done:** The pet stops when its centre reaches the cursor.
4. **Done:** The pet stops when the cursor leaves the canvas.
5. **Done:** The program follows MVC. `Pet` stores the location, `PetController` updates the location, and `PetView` contains the canvas and draws the image.

These are the five criteria in the assignment, worth six possible points in total. The teacher decides the actual grade. Submission is not confirmed.

## Run the application

1. Open this project in IntelliJ.
2. If IntelliJ asks, load or sync the Maven changes in `pom.xml`.
3. Open `src/main/java/org/example/Main.java` and run `Main`.
4. Move the mouse inside the white drawing area. Leave the mouse still and wait for the cat to reach it.
5. Move the mouse outside the drawing area to stop the cat.

The project uses JDK 25 and JavaFX 25.0.1, matching the existing assignment 6.2 project on this computer. The lecture's dependency example uses JavaFX 21.0.2. The solution uses the same basic JavaFX features as the lecture. The Maven plugin also allows `mvn javafx:run` when Maven is available in your terminal.

## What each class does

| File | Simple explanation |
|---|---|
| `org/example/Main.java` | Starts the application. |
| `model/Pet.java` | Stores `x` and `y`, the horizontal and vertical positions of the pet's centre. |
| `controller/PetController.java` | Stores the mouse position and moves the pet towards it in small steps. |
| `view/PetView.java` | Creates the window and canvas, receives mouse events, and draws the pet. |

The small PNG cat was created locally for this solution. The program loads it with `Image`, as the assignment suggests.

## How the code works

1. `Main` starts `PetView`.
2. The view creates the controller. The controller creates a `Pet` at `(250, 200)`.
3. Moving the mouse calls `setTarget(x, y)`. The target is where the pet should go.
4. A background thread waits 20 milliseconds between updates. `Platform.runLater` asks the JavaFX thread to call `updatePet`. The JavaFX thread handles the mouse events, position changes, and drawing.
5. `updatePet` calculates the direction and changes the pet's position by at most two pixels.
6. The controller calls `updateCanvas`. This clears the old drawing and draws the pet at its new position.
7. On arrival, `moving` becomes `false`. Leaving the canvas also makes `moving` false. Later updates then return immediately.
8. Closing the window interrupts the background thread so the program can finish.

The thread and `Platform.runLater` follow lecture section 6.3.4. Repeating the updates is the small adaptation needed to keep the pet moving after the mouse becomes still. No animation framework, FXML, database, or extra controls are needed.

## Understanding the movement calculation

This calculation is a Codex explanation of the assignment's direction-and-speed hint.

- `dx` is the horizontal distance to the target.
- `dy` is the vertical distance to the target.
- `Math.sqrt(dx * dx + dy * dy)` finds the straight-line distance.
- Dividing `dx` and `dy` by that distance gives the direction. Multiplying by `SPEED` makes the step two pixels long.

For example, if `dx = 3` and `dy = 4`, the distance is `5`. The next step moves `1.2` pixels horizontally and `1.6` pixels vertically. Together, this is a two-pixel step directly towards the cursor.

When the distance is two pixels or less, the controller puts the pet exactly at the target and stops. This prevents overshooting and avoids division by zero.

The position is the centre of the image. Drawing subtracts half the image size so the centre follows the cursor. At the canvas edges, part of the image can be clipped.

## Lecture alignment and sources

Course source: [6.3 Graphics, mouse and keyboard events, updating the GUI](https://github.com/vesavvo/Object-Oriented-Programming/blob/main/6.3_Graphics,_mouse_and_keyboard_events,_updating_the_GUI.md).

- **6.3.1:** `Canvas`, `GraphicsContext`, and drawing.
- **6.3.2:** Mouse events and event coordinates.
- **6.3.3:** A separate runner plus model, controller, and view.
- **6.3.4:** `Thread.sleep` and `Platform.runLater`.
- **Assignment: A virtual pet:** The image, following, stopping, and MVC requirements.

The local `demo_file/guigame` example was also inspected. This solution follows its separate model/controller/view structure. The read-only teacher repository in the study vault currently contains introductory examples only; it has no Module 6 GUI example. No additional teacher preference is assumed.

The lecture diagrams `game.png` and `guiclicks.png` were inspected. No linked resource needed for this solution was inaccessible. Page/slide numbers and deadline: **Not provided**.

Official API references: [GraphicsContext.drawImage](https://openjfx.io/javadoc/21/javafx.graphics/javafx/scene/canvas/GraphicsContext.html#drawImage(javafx.scene.image.Image,double,double,double,double)) and [Platform.runLater](https://openjfx.io/javadoc/21/javafx.graphics/javafx/application/Platform.html#runLater(java.lang.Runnable)).

## Checks performed

- Maven compilation passed.
- Temporary checks passed for diagonal direction, the two-pixel step, exact arrival, no movement after stopping, zero distance, and movement to a new target.
- A temporary JavaFX integration check passed for creating the window, drawing the image, periodic background updates, mouse handlers, arrival, and stopping after mouse exit.

The temporary check programs are outside the assignment project. The solution contains only the four Java classes and the pet image.

## Before submission

The five-item Done checklist above covers the assignment's requested status statement. Add the required version-specific GitHub links for each source file when preparing the Oma submission. GitHub links and submission status: **Not provided**. See the course's task return instructions for the exact submission process.
