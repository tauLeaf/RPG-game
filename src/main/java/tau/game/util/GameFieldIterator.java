package tau.game.util;

import tau.game.field.Tile;
import tau.game.field.GameField;
import tau.game.field.TileField;
import tau.game.units.Unit;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class GameFieldIterator implements Iterator<Unit> {
    private TileField tiles;
    private int x;
    private int y;
    private int width;

    public GameFieldIterator(GameField field) {
        this.tiles = field.getTiles();
        this.x = 0;
        this.y = field.getTiles().getHeight() - 1;
        this.width = field.getTiles().getWidth();
    }

    @Override
    public boolean hasNext() {
        for (; y >= 0; y--, x = 0) {
            for (; x < width; x++) {
                if (tiles.getTile(x, y).getUnit() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Unit next() {
        Unit tmp;
        if (hasNext()) {
            if (x == width - 1){
                tmp = tiles.getTile(x, y).getUnit();
                y--;
                x = 0;
                return tmp;
            }
            else {
                return tiles.getTile(x++, y).getUnit();
            }
        }
        else {
            throw new NoSuchElementException("GameFieldIterator doesn't have elements.");
        }
    }
}
