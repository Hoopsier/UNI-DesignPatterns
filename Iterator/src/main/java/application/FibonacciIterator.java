package application;

import java.util.Iterator;

public class FibonacciIterator implements Iterator<Long> {
  private long previous = 0;
  private long current = 1;
  private FibonacciSequence sequence;
  private int iteration = 0;

  public FibonacciIterator(FibonacciSequence sequence) {
    this.sequence = sequence;
  }

  @Override
  public boolean hasNext() {
    return iteration < 30;
  }

  @Override
  public Long next() {
    long result = previous;
    long next = sequence.next(previous, current);

    previous = current;
    current = next;
    iteration++;

    return result;
  }
}
