package blocks;

public class TileFactoryA implements TileFactoryC {
  // The test does `new TileFactoryA()`, so this MUST be public.
  public TileFactoryA() {}

  // Keep the no-arg version to satisfy TileFactoryC (if used elsewhere).
  @Override
  public Tile newTile() {
    // Pick any default; not used by your test but keeps the interface satisfied.
    return newTile(Tile.Color.GREEN);
  }

  // This is what the test calls: newTile(Tile.Color.GREEN/RED)
  public Tile newTile(final Tile.Color color) {
    return new Tile() {
      @Override
      public String getColor() {
        // test asserts "green"/"red" as lowercase strings
        switch (color) {
          case GREEN: return "green";
          case RED:   return "red";
          default:    return color.toString().toLowerCase();
        }
      }
      @Override
      public String toString() {
        return "Tile(" + getColor() + ")";
      }
    };
  }
}
