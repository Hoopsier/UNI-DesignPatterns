package application;

public class RightCommand implements Command {
  int[] cursorPos;

  RightCommand(int[] cursorPos) {
    this.cursorPos = cursorPos;
  }

  @Override
  public void activate() {
    if (cursorPos[0] == 7) {
      return;
    }
    cursorPos[0] += 1;
  }
}
