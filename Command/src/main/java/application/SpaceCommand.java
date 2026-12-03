package application;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SpaceCommand implements Command {
  int[] cursorPos;
  HBox column;

  SpaceCommand(int[] cursorPos, HBox column) {
    this.cursorPos = cursorPos;
    this.column = column;
  }

  @Override
  public void activate() {
    VBox row = (VBox) column.getChildren().get(cursorPos[0]);
    Rectangle pixel = (Rectangle) row.getChildren().get(cursorPos[1]);
    if (pixel.getFill() == Color.ROYALBLUE) {
      pixel.setFill(Color.ALICEBLUE);
      return;
    }
    pixel.setFill(Color.ROYALBLUE);
  }
}
