package application;

public class DownCommand implements Command {
  int[] cursorPos;

  DownCommand(int[] cursorPos) {
    this.cursorPos = cursorPos;
  }

  @Override
  public void activate() {
    if (cursorPos[1] == 7) {
      return;
    }
    cursorPos[1] += 1;
  }
}
