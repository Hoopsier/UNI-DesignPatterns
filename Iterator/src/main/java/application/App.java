package application;

public class App {

  public static void main(String[] args) {

    Sequence sequence = new FibonacciSequence();

    for (long number : sequence) {
      System.out.println(number);
    }
  }
}
