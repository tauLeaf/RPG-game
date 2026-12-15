package tau.game.save_system.data;

import tau.game.field.Tile;
import tau.game.field.buildings.Base;
import tau.game.field.terrain.Flat;
import tau.game.logger.Logger;
import tau.game.units.Unit;

import java.util.List;

public class FieldData {
    private int width;
    private int height;
    private int[][] tiles;

    public int getWidth() {
        return width;
    }

    public int[][] getTiles() {
        return tiles;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setTiles(int[][] tiles) {
        this.tiles = tiles;
    }

    public void tilesToInt(Tile[][] tiles) {
        this.tiles = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (tiles[y][x].getTerrain().toString().equals("FLAT")) {
                    this.tiles[y][x] = 0;
                }
                else if (tiles[y][x].getTerrain().toString().equals("HILL")) {
                    this.tiles[y][x] = 1;
                }
                else if (tiles[y][x].getTerrain().toString().equals("FOREST")) {
                    this.tiles[y][x] = 2;
                }
                else if (tiles[y][x].getTerrain().toString().equals("MOUNTAINS")) {
                    this.tiles[y][x] = 3;
                }
            }
        }
    }
}
