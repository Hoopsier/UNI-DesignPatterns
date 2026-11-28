package application;

import java.util.Iterator;

public class FibonacciSequence implements Sequence {

  public Iterator<Long> iterator() {
    return new FibonacciIterator(this);
  }

  public long next(long previous, long current) {
    return previous + current;
  }
}
