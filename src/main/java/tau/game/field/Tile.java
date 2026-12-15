package tau.game.field;

import tau.game.field.buildings.Building;
import tau.game.field.objects.NeutralObject;
import tau.game.field.terrain.Flat;
import tau.game.field.terrain.Terrain;
import tau.game.units.Unit;

public class Tile {
    private Unit unit;
    private Terrain terrain;
    private NeutralObject object;
    private Building building;

    public Tile() {}

    public Tile(Unit unit) {
        this.unit = unit;
        this.terrain = new Flat();
    }

    public Tile(Terrain terrain) {
        this.unit = null;
        this.terrain = terrain;
    }

    public Tile(Unit unit, Terrain terrain) {
        this.unit = unit;
        this.terrain = terrain;
    }

    public Tile(Terrain terrain, NeutralObject object) {
        this.unit = null;
        this.terrain = terrain;
        this.object = object;
    }

    public Tile(Unit unit, Terrain terrain, NeutralObject object, Building building) {
        this.unit = unit;
        this.terrain = terrain;
        this.object = object;
        this.building = building;
    }

    public Unit getUnit() {
        return unit;
    }

    public Terrain getTerrain() {
        return terrain;
    }

    public NeutralObject getObject() {
        return object;
    }

    public Building getBuilding() {
        return building;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void setTerrain(Terrain terrain) {
        this.terrain = terrain;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    public void setObject(NeutralObject object) {
        this.object = object;
    }

    public Tile copy() {
        Tile tile = new Tile(null, null, null, null);
        if (unit != null) {
            tile.setUnit(unit.copy());
        }
        if (terrain != null) {
            tile.setTerrain(terrain.copy());
        }
        if (object != null) {
            tile.setObject(object.copy());
        }
        if (building != null) {
            tile.setBuilding(building.copy());
        }

        return tile;
    }
}

