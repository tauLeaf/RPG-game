package tau.game.field;

import tau.game.attribute.Direction;
import tau.game.field.buildings.Base;
import tau.game.field.buildings.BuildingType;
import tau.game.field.objects.NeutralObject;
import tau.game.field.terrain.Flat;
import tau.game.field.terrain.Terrain;
import tau.game.field.terrain.TerrainProxy;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.save_system.data.FieldData;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.util.GameFieldIterator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameField implements Iterable<Unit> {
    private int width;
    private int height;
    private List<Unit> units;
    private Base base;
    private Tile[][] tiles;

    private Logger logger;

    public GameField(int width, int height, Logger logger) {
        this.width = width;
        this.height = height;
        this.logger = logger;
        tiles = new Tile[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = new Tile(null, new Flat());
            }
        }

        units = new ArrayList<>();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Logger getLogger() {
        return logger;
    }

    public Tile getTile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. getTile has been aborted."));
            throw new IllegalArgumentException("x, y are out of boundaries");
        }
        return tiles[y][x];
    }

    public void setTile(Tile tile, int x, int y) {
        if (x >= width || x < 0 || y >= height || y < 0) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. setTile has been aborted."));
            throw new IndexOutOfBoundsException("x,y in setTitle is not allow");
        }
        tiles[y][x] = tile;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public Terrain getTerrainProxy(int x, int y) {
        return new TerrainProxy(tiles[y][x].getTerrain());
    }

    public List<Unit> getUnits() {
        return units;
    }

    public void setUnits(List<Unit> units) {
        this.units = units;
    }

    public List<NeutralObject> getNeutralObjects() {
        List<NeutralObject> neutralObjects = new ArrayList<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (tiles[y][x].getObject() != null) {
                    neutralObjects.add(tiles[y][x].getObject());
                }
            }
        }
        return neutralObjects;
    }

    public NeutralObject getNeutralObjectAt(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. getNeutralObjectAt has been aborted."));
            throw new IllegalArgumentException("x, y are out of boundaries");
        }
        return tiles[y][x].getObject();
    }

    public void setNeutralObjectAt(NeutralObject object, int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. setNeutralObjectAt has been aborted."));
            throw new IllegalArgumentException("x, y are out of boundaries");
        }
        tiles[y][x].setObject(object);
    }

    public void setBase(Base base, int x, int y) {
        if (x >= width || x < 0 || y >= height || y < 0) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. setBase has been aborted."));
            throw new IndexOutOfBoundsException("x,y in setBase is not allow");
        }
        this.base = base;
        tiles[y][x].setBuilding(base);
    }

    public Base createBase(int x, int y) {
        if (x >= width || x < 0 || y >= height || y < 0) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. createBase has been aborted."));
            throw new IndexOutOfBoundsException("x,y in createBase is not allow");
        }
        base = new Base(x, y, logger);
        tiles[y][x].setBuilding(base);
        return base;
    }

    public void createBuilding(BuildingType type, int x, int y) {
        tiles[y][x].setBuilding(base.createBuilding(type));
    }

    public Unit getUnit(int id) {
        for (Unit unit : units) {
            if (unit.getId() == id) {
                return unit;
            }
        }
        return null;
    }

    public Unit getUnit(int x, int y) {
        Unit unit = tiles[y][x].getUnit();
        if (unit != null) {
            return unit;
        }
        return null;
    }

    public void setUnit(Unit unit, int x, int y) {
        if (x >= width || x < 0 || y >= height || y < 0) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x, y are out of boundaries. setUnit has been aborted."));
            throw new IndexOutOfBoundsException("x,y in setUnit is not allow");
        }
        tiles[y][x].setUnit(unit);
    }

    public Unit createUnit(UnitType type, int x, int y) {
        Unit unit = base.createUnit(type, x, y, logger);
        units.add(unit);
        tiles[y][x].setUnit(unit);

        return unit;
    }

    public void removeUnit(int id) {
        Unit unit = getUnit(id);
        if (unit == null) {
            System.out.println("UnitID:" + id + " has not found");

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "UnitID:" + id + " has not found. Invalid removeUnit operation"));
            return;
        }
        tiles[unit.getY()][unit.getX()].setUnit(null);

        base.removeUnit(unit);
        units.remove(unit);
    }

    public void removeUnit(int x, int y) {
        Unit unit = getUnit(x, y);
        if (unit == null) {
            System.out.println("Unit in (" + x + ", " + y + ") has not found");

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Unit in (" + x + ", " + y + ") has not found"));
        }
        tiles[y][x].setUnit(null);

        base.removeUnit(unit);
        units.remove(unit);
    }

    public boolean moveUnit(Unit unit, Direction direction) {
        int speed = unit.getSpeed();
        int x = unit.getX();
        int y = unit.getY();
        Terrain terrain;

        Unit temporaryRef = unit;
        tiles[y][x].setUnit(null);
        switch (direction) {
            case UP -> {
                if (y < height - 1 && tiles[y+1][x].getUnit() == null) {
                    terrain = getTerrainProxy(x, y + 1);

                    if (terrain.isPassable(unit.getType())) {
                        speed = (int) (speed * terrain.getSpeedModifier(unit.getType()));
                        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.ENV,
                                unit + " take speedModifier=" + terrain.getSpeedModifier(unit.getType()) +
                                "; speed=" + speed));

                        if (speed > 0) {
                            tiles[y + 1][x].setUnit(temporaryRef);
                            unit.setY(y + 1);

                            unit.setSpeed(--speed);
                            System.out.println(unit + " move from " + "(" + unit.getX() +
                                    ", " + (unit.getY() - 1) + ")" + " to " + "(" + (unit.getX()) +
                                    ", " + unit.getY() + ")");
                            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.UNIT,
                                    unit + " move from " + "(" + unit.getX() +
                                            ", " + (unit.getY() - 1) + ")" + " to " + "(" + (unit.getX()) +
                                            ", " + unit.getY() + ")"));
                            return true;
                        }
                    }
                }
            }
            case DOWN -> {
                if (y > 0 && tiles[y-1][x].getUnit() == null) {
                    terrain = getTerrainProxy(x, y - 1);

                    if (terrain.isPassable(unit.getType())) {
                        speed = (int) (speed * terrain.getSpeedModifier(unit.getType()));
                        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.ENV,
                                unit + " take speedModifier=" + terrain.getSpeedModifier(unit.getType()) +
                                        "; speed=" + speed));

                        if (speed > 0) {
                            tiles[y - 1][x].setUnit(temporaryRef);
                            unit.setY(y - 1);

                            unit.setSpeed(--speed);
                            System.out.println(unit + " move from " + "(" + unit.getX() +
                                    ", " + (unit.getY() + 1) + ")" + " to " + "(" + (unit.getX()) +
                                    ", " + unit.getY() + ")");
                            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.UNIT,
                                    unit + " move from " + "(" + unit.getX() +
                                            ", " + (unit.getY() + 1) + ")" + " to " + "(" + (unit.getX()) +
                                            ", " + unit.getY() + ")"));
                            return true;
                        }
                    }
                }
            }
            case LEFT -> {
                if (x > 0 && tiles[y][x-1].getUnit() == null) {
                    terrain = getTerrainProxy(x - 1, y);

                    if (terrain.isPassable(unit.getType())) {
                        speed = (int) (speed * terrain.getSpeedModifier(unit.getType()));
                        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.ENV,
                                unit + " take speedModifier=" + terrain.getSpeedModifier(unit.getType()) +
                                        "; speed=" + speed));

                        if (speed > 0) {
                            tiles[y][x - 1].setUnit(temporaryRef);
                            unit.setX(x - 1);

                            unit.setSpeed(--speed);
                            System.out.println(unit + " move from " + "(" + (unit.getX() + 1) +
                                    ", " + unit.getY() + ")" + " to " + "(" + (unit.getX()) +
                                    ", " + unit.getY() + ")");
                            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.UNIT,
                                    unit + " move from " + "(" + (unit.getX() + 1) +
                                            ", " + unit.getY() + ")" + " to " + "(" + (unit.getX()) +
                                            ", " + unit.getY() + ")"));
                            return true;
                        }
                    }
                }
            }
            case RIGHT -> {
                if (x < width - 1 && tiles[y][x+1].getUnit() == null) {
                    terrain = getTerrainProxy(x + 1, y);

                    if (terrain.isPassable(unit.getType())) {
                        speed = (int) (speed * terrain.getSpeedModifier(unit.getType()));
                        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.ENV,
                                unit + " take speedModifier=" + terrain.getSpeedModifier(unit.getType()) +
                                        "; speed=" + speed));

                        if (speed > 0) {
                            tiles[y][x + 1].setUnit(temporaryRef);
                            unit.setX(x + 1);

                            unit.setSpeed(--speed);
                            System.out.println(unit + " move from " + "(" + (unit.getX() - 1) +
                                    ", " + unit.getY() + ")" + " to " + "(" + (unit.getX()) +
                                    ", " + unit.getY() + ")");
                            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.UNIT,
                                    unit + " move from " + "(" + (unit.getX() - 1) +
                                            ", " + unit.getY() + ")" + " to " + "(" + (unit.getX()) +
                                            ", " + unit.getY() + ")"));
                            return true;
                        }
                    }
                }
            }
        }
        tiles[y][x].setUnit(temporaryRef);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.UNIT,
                unit + " stayed in place."));

        return false;
    }

    public void clear() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = null;
            }
        }
        units.clear();
        base = null;
    }

    public void cloneUnit(Unit unit) {

    }

    public void printUnitStats() {
        System.out.println("Units:");
        for (Unit unit : units) {
            System.out.println("  " + unit + ";");
        }
    }

    public GameField copy() {
        GameField newField = new GameField(this.getWidth(), this.getHeight(), logger);

        for (int y = height - 1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                newField.setTile(tiles[y][x].copy(), x, y);
            }
        }
        return newField;
    }

    @Override
    public Iterator<Unit> iterator() {
        return new GameFieldIterator(this);
    }

    public FieldData getFieldData() {
        FieldData fieldData = new FieldData();
        fieldData.setWidth(width);
        fieldData.setHeight(height);
        fieldData.tilesToInt(tiles);

        return fieldData;
    }
}