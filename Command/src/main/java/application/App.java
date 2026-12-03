package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/** Hello world. */
public class App extends Application {
  HBox column = new HBox();
  VBox[] rows = {
    new VBox(), new VBox(), new VBox(), new VBox(), new VBox(), new VBox(), new VBox(), new VBox()
  };
  int[] selected = new int[2]; // X, Y
  Command right = new RightCommand(selected);
  Command up = new UpCommand(selected);
  Command down = new DownCommand(selected);
  Command left = new LeftCommand(selected);
  Command space = new SpaceCommand(selected, column);
  Command log = new LogCommand(column);

  @Override
  public void start(Stage primaryStage) throws Exception {
    VBox root = new VBox();
    Button logButton = new Button();
    logButton.setText("Log State");
    logButton.setFocusTraversable(false);
    for (VBox row : rows) {
      for (int col = 0; col < 8; col++) {
        Rectangle pixel = new Rectangle(128, 128, Color.ROYALBLUE);
        row.getChildren().add(pixel);
      }
      column.getChildren().add(row);
    }
    root.getChildren().addAll(logButton, column);
    Scene scene = new Scene(root);
    logButton.setOnAction(event -> {
      log.activate();
    });
    scene.setOnKeyPressed(event -> {
      if (event.getCode() == KeyCode.SPACE) {
        space.activate();
      }

      if (event.getCode() == KeyCode.UP) {
        up.activate();
      }

      if (event.getCode() == KeyCode.DOWN) {
        down.activate();
      }

      if (event.getCode() == KeyCode.LEFT) {
        left.activate();
      }

      if (event.getCode() == KeyCode.RIGHT) {
        right.activate();
      }
      // String keyText = event.getCode().toString();
      // System.out.println(keyText);
    });
    primaryStage.setTitle("Command");
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}
