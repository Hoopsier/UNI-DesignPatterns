package application;

import java.util.Iterator;

public interface Sequence extends Iterable<Long> {
  Iterator<Long> iterator();
}
