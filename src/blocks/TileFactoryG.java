package blocks;

public final class TileFactoryG implements TileFactoryC {
    private static final TileFactoryG INSTANCE = new TileFactoryG();

    private TileFactoryG() {}

    public static TileFactoryG getInstance() {
        return INSTANCE;
    }

    @Override
    public Tile newTile() {
        return new Tile() {
            @Override
            public String getColor() {
                return "green";
            }

            @Override
            public String toString() {
                return "Tile(green)";
            }
        };
    }
}
