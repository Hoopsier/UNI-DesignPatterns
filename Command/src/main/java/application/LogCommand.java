package application;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class LogCommand implements Command {
  HBox column;

  LogCommand(HBox column) {
    this.column = column;
  }

  @Override
  public void activate() {
    int[] pos = {0, 0};
    for (; pos[0] < 8; pos[0]++) {
      for (pos[1] = 0; pos[1] < 8; pos[1]++) {
        VBox row = (VBox) column.getChildren().get(pos[0]);
        Rectangle pixel = (Rectangle) row.getChildren().get(pos[1]);
        if (pixel.getFill() == Color.ROYALBLUE) {
          System.out.printf("[%d,%d] : %d, ", pos[0], pos[1], 1);
          continue;
        }
        System.out.printf("[%d,%d] : %d, ", pos[0], pos[1], 0);
      }
      System.out.println();
    }
  }
}
