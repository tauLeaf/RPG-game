package tau.game;

import tau.game.attribute.Direction;
import tau.game.field.Base;
import tau.game.field.GameField;
import tau.game.field.Tile;
import tau.game.field.objects.NeutralObject;
import tau.game.units.UnitType;
import tau.game.units.Unit;
import tau.game.util.GameFieldDraw;

public class GameController {
    private GameField field;
    private Base base;

    public GameController(int width, int height) {
        if (width < 0 || height < 0) {
            System.out.println("Error: width or height is not available.");
            return;
        }

        field = new GameField(width, height);
        base = null;
    }

    public int getWidth() {
        return field.getWidth();
    }

    public int getHeight() {
        return field.getHeight();
    }

    public Unit getUnit(int id) {
        return field.getUnit(id);
    }

    public Unit getUnit(int x, int y) {
        return field.getUnit(x, y);
    }

    public GameField getField() {
        return field;
    }

    public Tile getTile(int x, int y) {
        return field.getTile(x, y);
    }

    public void setNeutralObjectAt(NeutralObject object, int x, int y) {
        field.setNeutralObjectAt(object, x, y);
    }

    public void createBase(int x, int y) {
        base = field.createBase(x, y);
    }

    public void addUnit(UnitType type, int x, int y) {
        if (x >= getWidth() || x < 0 || y >= getHeight() || y < 0) {
            throw new IndexOutOfBoundsException("x,y in addUnit is not allow");
        }
        field.createUnit(type, x, y);
    }

    public void removeUnit(int id) {
        field.removeUnit(id);
    }

    public void removeUnit(int x, int y) {
        field.removeUnit(x, y);
    }

    public void moveUnit(Unit unit, Direction direction) {
        while (unit.getSpeed() > 0) {
            if (field.moveUnit(unit, direction)) {
                if (field.getTile(unit.getX(), unit.getY()).getNeutralObjectAt() != null) {
                    NeutralObject object = field.getTile(unit.getX(), unit.getY()).getNeutralObjectAt();
                    object.interact(unit);
                    field.getTile(unit.getX(), unit.getY()).setObject(null);
                }
                GameFieldDraw.drawField(this);
            }
            else {
                break;
            }
        }
    }

    public GameController copyGameController() {
        GameController newGame = new GameController(field.getWidth(), field.getHeight());

        newGame.field = this.field.copy();
        newGame.base = this.base;

        return newGame;
    }


    public void clear() {
        field.clear();
        field = null;
        base = null;
    }
}
