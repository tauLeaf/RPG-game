package tau.game.field.buildings;

import tau.game.units.EventType;
import tau.game.units.UnitEvent;
import tau.game.util.Observer;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.units.cavalry.factory.ChariotFactory;
import tau.game.units.cavalry.factory.HorsemanFactory;
import tau.game.units.infantry.factory.IroncladFactory;
import tau.game.units.infantry.factory.SwordsmanFactory;
import tau.game.units.ranged.factory.CrossbowmanFactory;
import tau.game.units.ranged.factory.ScoutFactory;

import java.time.LocalTime;
import java.util.ArrayList;

public class Base extends Building implements Observer {
    private int x;
    private int y;
    private int currentUnitAmount;
    private int maxUnitAmount;
    private int defenseLevel;
    private int resourceAmount;
    private int storageResourceAmount;
    private boolean canResearch;
    private int researchLevel;
    private int researchCost;
    private int healCost;
    private ArrayList<Building> buildings;

    public Base(int x, int y) {
        this.x = x;
        this.y = y;
        currentUnitAmount = 0;
        maxUnitAmount = 2;
        defenseLevel = 10;
        resourceAmount = 100;
        storageResourceAmount = 0;
        canResearch = false;
        researchLevel = 0;
        researchCost = 50;
        healCost = 20;

        buildings = new ArrayList<>();

    }

    public Base(int x, int y, int currentUnitAmount, int maxUnitAmount, int defenseLevel, int resources,
                ArrayList<Building> buildings) {
        this.x = x;
        this.y = y;
        this.currentUnitAmount = currentUnitAmount;
        this.maxUnitAmount = maxUnitAmount;
        this.defenseLevel = defenseLevel;
        this.resourceAmount = resources;

        this.buildings = buildings;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getCurrentUnitAmount() {
        return currentUnitAmount;
    }

    public int getMaxUnitAmount() {
        return maxUnitAmount;
    }

    public int getResourceAmount() {
        return resourceAmount;
    }

    public void decreaseResourceAmount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("The cost is < 0");
        }
        resourceAmount -= amount;
    }

    public void increaseResourceAmount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("The cost is < 0");
        }
        resourceAmount += amount;
    }

    public Building createBuilding(BuildingType type) {
        switch (type) {
            case BARRACKS -> {
                Building barracks = new Barracks();
                buildings.add(barracks);
                maxUnitAmount++;

                return barracks;
            }
            case TRAINING_CAMP -> {
                TrainingCamp trainingCamp = new TrainingCamp();
                buildings.add(trainingCamp);
                canResearch = true;

                return trainingCamp;
            }
            default -> {
                System.out.println("BuildingType in createBuilding is not defined");
                return null;
            }
        }
    }

    public boolean deleteBuilding(int id) {
        for (Building building : buildings) {
            if (building.getId() == id) {
                buildings.remove(building);
                maxUnitAmount--;
                return true;
            }
        }
        System.out.println("Building has not found");
        return false;
    }

    public Unit createUnit(UnitType type, int x, int y) {
        Unit unit = switch (type) {
            case SWORDSMAN -> new SwordsmanFactory().createUnit(x, y);
            case IRONCLAD -> new IroncladFactory().createUnit(x, y);
            case CROSSBOWMAN -> new CrossbowmanFactory().createUnit(x, y);
            case SCOUT -> new ScoutFactory().createUnit(x, y);
            case CHARIOT -> new ChariotFactory().createUnit(x, y);
            case HORSEMAN -> new HorsemanFactory().createUnit(x, y);
        };
        currentUnitAmount++;

        unit.subscribe(this);
        unit.notifyObjects(new UnitEvent(EventType.CREATED, unit.getId(), 0, LocalTime.now()));

        return unit;
    }

    public boolean removeUnit(Unit unit) {
        unit.notifyObjects(new UnitEvent(EventType.DESTROYED, unit.getId(), 0, LocalTime.now()));
        unit.unsubscribe(this);

        return true;
    }

    public void onUnitEvent(UnitEvent event) {
        switch (event.getType()) {
            case EventType.CREATED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been created");
            }
            case EventType.DAMAGED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been damaged");
            }
            case EventType.DESTROYED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been destroyed");
            }
            case EventType.RESOURCES_FOUND -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has founded resources");
            }
        }
    }

    public void research() {
        if (resourceAmount < researchCost) {
            System.out.println("Not enough resources");
            return;
        }
        resourceAmount -= researchCost;
        researchLevel += 1;

        System.out.println("Base complete research, now researchLevel=" + researchLevel);
    }

    public void putResourceInStorage(int amount) {
        if (resourceAmount < amount) {
            System.out.println("Not enough resources");
            return;
        }
        resourceAmount -= amount;
        storageResourceAmount += amount;

        System.out.println("Resource=" + amount + " put in Storage, now storageResourceAmount="
                + storageResourceAmount);
    }

    public void pullResourceInStorage(int amount) {
        if (storageResourceAmount < amount) {
            System.out.println("Not enough resources");
            return;
        }
        resourceAmount += amount;
        storageResourceAmount -= amount;

        System.out.println("Resource=" + amount + " pull from Storage, now storageResourceAmount="
                + storageResourceAmount);
    }

    public void printBuildingStats() {
        System.out.println("Building stats:");
        System.out.println("  " + this + ";");

        for (Building building : buildings) {
            System.out.println("  " + building + ";");
        }
    }

    public void printResourceAmount() {
        System.out.println("Resource amount=" + resourceAmount);
    }

    public boolean isEmptyUnitAmount() {
        return currentUnitAmount == 0;
    }

    @Override
    public Base copy() {
        return new Base(x, y, currentUnitAmount, maxUnitAmount, defenseLevel, resourceAmount, buildings);
    }

    @Override
    public String toString() {
        return "Base, id=" + id + ", (" + x + ", " + y + ")";
    }
}
