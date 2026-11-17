package tau.game.field;

import tau.game.util.GameFieldIterator;
import tau.game.attribute.Move;
import tau.game.units.Unit;
import tau.game.units.UnitFactory;

import java.util.ArrayList;
import java.util.Iterator;

public class GameField implements Iterable<Unit> {
    private int maxUnits;

    private ArrayList<Unit> units;
    private TileField tiles;

    public GameField(int width, int height) {
        if (width < 0 || height < 0) {
            System.out.println("Error: width or height is not available.");
            return;
        }
        this.maxUnits = width * height;
        this.units = new ArrayList<Unit>();

        this.tiles = new TileField(width, height);

    }

    public void addUnit(UnitFactory factory, int x, int y) {
        if (units.size() == maxUnits) {
            throw new IllegalStateException("Error: Unit limit exceeded");
        }
        Unit unit = factory.createUnit(x, y);
        units.add(unit);
        tiles.getTile(x, y).setUnit(unit);
    }

    public Unit getUnit(int index) {
        return units.get(index);
    }

    public Unit getUnit(int x, int y) {
        return tiles.getTile(x, y).getUnit();
    }

    public TileField getTiles() {
        return tiles;
    }

    public int getWidth() {
        return tiles.getWidth();
    }

    public int getHeight() {
        return tiles.getHeight();
    }

    public void removeUnit(int index) {
        Unit unit = units.get(index);
        if (unit != null) {
            units.remove(unit);
            tiles.getTile(unit.getX(), unit.getY()).setUnit(null);
        }
    }

    public void removeUnit(int x, int y) {
        Unit unit = tiles.getTile(x, y).getUnit();
        if (unit != null) {
            units.remove(unit);
            tiles.getTile(x, y).setUnit(null);
        }
    }

    public void moveUnit(Unit unit) {
        Move moveUnit = unit.getMove();
        int speed = moveUnit.getSpeed();
        int x = unit.getX();
        int y = unit.getY();
        int width = tiles.getWidth();
        int height = tiles.getHeight();

        Unit temporaryRef = tiles.getTile(x, y).getUnit();
        tiles.getTile(x, y).setUnit(null);
        switch (moveUnit.getDirection()) {
            case UP -> {
                if (y + speed > height - 1) {
                    tiles.getTile(x, height - 1).setUnit(temporaryRef);
                    unit.setY(height - 1);
                }
                else {
                    tiles.getTile(x, y + speed).setUnit(temporaryRef);
                    unit.setY(y + speed);
                }
            }
            case DOWN -> {
                if (y - speed < 0) {
                    tiles.getTile(x, 0).setUnit(temporaryRef);
                    unit.setY(0);
                }
                else {
                    tiles.getTile(x, y - speed).setUnit(temporaryRef);
                    unit.setY(y - speed);
                }
            }
            case LEFT -> {
                if (x - speed < 0) {
                    tiles.getTile(0, y).setUnit(temporaryRef);
                    unit.setX(0);
                }
                else {
                    tiles.getTile(x - speed, y).setUnit(temporaryRef);
                    unit.setX(x - speed);
                }
            }
            case RIGHT -> {
                if (x + speed > width - 1) {
                    tiles.getTile(width - 1, y).setUnit(temporaryRef);
                    unit.setX(width - 1);
                }
                else {
                    tiles.getTile(x + speed, y).setUnit(temporaryRef);
                    unit.setX(x + speed);
                }
            }
        }
    }

    public GameField copyGameField() {
        GameField newField = new GameField(tiles.getWidth(), tiles.getHeight());

        for (Unit unit : this.units) {
            newField.units.add(unit.clone());
        }

        newField.tiles = this.tiles.copy(this.getTiles());

        return newField;
    }

    public int size() {
        return units.size();
    }

    public boolean isEmpty() {
        return units.isEmpty();
    }

    public void clear() {
        units.clear();
        tiles.clear();
    }

    @Override
    public Iterator<Unit> iterator() {
        return new GameFieldIterator(this);
    }
}
