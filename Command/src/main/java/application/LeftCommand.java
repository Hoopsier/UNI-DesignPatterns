package application;

public class LeftCommand implements Command {
  int[] cursorPos;

  LeftCommand(int[] cursorPos) {
    this.cursorPos = cursorPos;
  }

  @Override
  public void activate() {
    if (cursorPos[0] == 0) {
      return;
    }
    cursorPos[0] -= 1;
  }
}
