package tau.game.util;

import tau.game.field.GameField;
import tau.game.units.Unit;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class GameFieldIterator implements Iterator<Unit> {
    private GameField field;
    private int x;
    private int y;
    private int width;

    public GameFieldIterator(GameField field) {
        this.field = field;
        this.x = 0;
        this.y = field.getHeight() - 1;
        this.width = field.getWidth();
    }

    @Override
    public boolean hasNext() {
        for (; y >= 0; y--, x = 0) {
            for (; x < width; x++) {
                if (field.getTile(x, y).getUnit() != null) {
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
                tmp = field.getTile(x, y).getUnit();
                y--;
                x = 0;
                return tmp;
            }
            else {
                return field.getTile(x++, y).getUnit();
            }
        }
        else {
            throw new NoSuchElementException("GameFieldIterator doesn't have elements.");
        }
    }
}
