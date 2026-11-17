package tau.game.field;

import tau.game.field.terrain.Flat;

public class TileField {
    private int width;
    private int height;


    private Tile[][] tiles;

    public TileField(Tile[][] tiles) {
        this.tiles = tiles;
    }

    public TileField(int width, int height) {
        this.width = width;
        this.height = height;
        tiles = new Tile[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = new Tile(null, new Flat());
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Tile getTile(int x, int y) {
        return tiles[y][x];
    }

    public void setTile(Tile tile, int x, int y) {
        if (x >= width || x < 0 || y >= height || y < 0) {
            throw new IndexOutOfBoundsException("x,y in setTitle is not allow");
        }
        tiles[y][x] = tile;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public void clear() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = null;
            }
        }
    }

    public TileField copy(TileField tiles) {
        TileField newTiles = new TileField(tiles.getWidth(), tiles.getHeight());

        for (int y = height - 1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                newTiles.setTile(tiles.getTile(x, y), x, y);
            }
        }
        return newTiles;
    }

}
