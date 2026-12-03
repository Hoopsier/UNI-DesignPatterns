package application;

public class UpCommand implements Command {
  int[] cursorPos;

  UpCommand(int[] cursorPos) {
    this.cursorPos = cursorPos;
  }

  @Override
  public void activate() {
    if (cursorPos[1] == 0) {
      return;
    }
    cursorPos[1] -= 1;
  }
}
