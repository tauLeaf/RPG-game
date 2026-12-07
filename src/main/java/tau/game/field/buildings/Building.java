package tau.game.field.buildings;

import tau.game.util.Identifier;

public abstract class Building {
    protected int id;

    public Building() {
        id = Identifier.generateId();
    }

    public int getId() {
        return id;
    }

    public abstract Building copy();

    @Override
    public String toString() {
        return "Unknown building";
    }
}
