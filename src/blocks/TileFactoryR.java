package blocks;

public final class TileFactoryR implements TileFactoryC{
	private static final TileFactoryR INSTANCE = new TileFactoryR();
	private TileFactoryR() {}
	
	public static TileFactoryR getInstance() {
		return INSTANCE;
	}
@Override
public Tile newTile() {
	return new Tile() {
	@Override
	public String getColor() {
		return "red";
	}
	
	@Override
	public String toString() {
		return "Tile(red)";
	}
	};
}
}
