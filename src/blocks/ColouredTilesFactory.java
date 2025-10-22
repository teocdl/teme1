package blocks;

import java.util.HashMap;
import java.util.Map;


public final class ColouredTilesFactory {
  private final int n;
  private final Map<Integer, ColouredTile> cache = new HashMap<>();

  public ColouredTilesFactory(int numberOfColors) {
    if (numberOfColors <= 0) throw new IllegalArgumentException("N must be > 0");
    this.n = numberOfColors;
  }

  
  public synchronized ColouredTile createTile(final int colorNumber) {
    if (colorNumber < 1 || colorNumber > n)
      throw new IllegalArgumentException("Invalid color number: " + colorNumber);

    return cache.computeIfAbsent(colorNumber, c -> new ColouredTile() {
      @Override public int getColorNumber() { return c; }
      @Override public String getColor()   { return "color " + c; } // satisfies Tile
      @Override public String toString()   { return "ColouredTile(" + c + ")"; }
    });
  }

  public int numberOfColors() { return n; }
}
