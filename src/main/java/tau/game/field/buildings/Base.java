package tau.game.field.buildings;

import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.save_system.data.BaseData;
import tau.game.save_system.data.UnitData;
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

import java.time.LocalDateTime;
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

    private Logger logger;

    public Base(int x, int y, Logger logger) {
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
        this.logger = logger;
    }

    public Base(int x, int y, int currentUnitAmount, int maxUnitAmount, int defenseLevel, int resourceAmount,
                int storageResourceAmount, boolean canResearch, int researchLevel, int researchCost, int healCost,
                ArrayList<Building> buildings, Logger logger) {
        this.x = x;
        this.y = y;
        this.currentUnitAmount = currentUnitAmount;
        this.maxUnitAmount = maxUnitAmount;
        this.defenseLevel = defenseLevel;
        this.resourceAmount = resourceAmount;
        this.storageResourceAmount = storageResourceAmount;
        this.canResearch = canResearch;
        this.researchLevel = researchLevel;
        this.researchCost = researchCost;
        this.healCost = healCost;

        this.buildings = buildings;
        this.logger = logger;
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
            System.out.println("The amount is < 0. The resource amount hasn't changed");

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                    "The amount is < 0. The resource amount hasn't changed. Invalid DecreaseResourceAmount"));
            return;
        }
        resourceAmount -= amount;

        System.out.println("Resource amount decreased: now resourceAmount=" + resourceAmount);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                "Resource amount decreased on " + amount + ": \n"
                        + (resourceAmount+amount) + " - " + amount + " = " + resourceAmount));
    }

    public void increaseResourceAmount(int amount) {
        if (amount < 0) {
            System.out.println("The amount is < 0. The resource amount hasn't changed");

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                    "The amount is < 0. The resource amount hasn't changed. Invalid IncreaseResourceAmount"));
            return;
        }
        resourceAmount += amount;

        System.out.println("Resource amount increased: now resourceAmount=" + resourceAmount);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                "Resource amount increased on " + amount + ": \n"
                        + (resourceAmount) + " - " + amount + " = " + resourceAmount));
    }

    public Building createBuilding(BuildingType type) {
        switch (type) {
            case BARRACKS -> {
                Building barracks = new Barracks();
                buildings.add(barracks);
                maxUnitAmount++;

                System.out.println("Barracks has been created.");

                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        "Barracks has been created in createBuilding."));

                return barracks;
            }
            case TRAINING_CAMP -> {
                TrainingCamp trainingCamp = new TrainingCamp();
                buildings.add(trainingCamp);
                canResearch = true;

                System.out.println("TrainingCamp has been created.");

                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        "TrainingCamp has been created in createBuilding."));

                return trainingCamp;
            }
            default -> {
                System.out.println("BuildingType is not defined");

                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                        "BuildingType in createBuilding is not defined. Invalid operation"));
                return null;
            }
        }
    }

    public boolean deleteBuilding(int id) {
        for (Building building : buildings) {
            if (building.getId() == id) {
                buildings.remove(building);

                System.out.println(building + "has been deleted");

                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        building + "has been deleted in deleteBuilding."));

                maxUnitAmount--;
                return true;
            }
        }
        System.out.println("BuildingType has not found");

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                "BuildingType has not found. Invalid operation"));
        return false;
    }

    public Unit createUnit(UnitType type, int x, int y, Logger logger) {
        Unit unit = switch (type) {
            case SWORDSMAN -> new SwordsmanFactory().createUnit(x, y, logger);
            case IRONCLAD -> new IroncladFactory().createUnit(x, y, logger);
            case CROSSBOWMAN -> new CrossbowmanFactory().createUnit(x, y, logger);
            case SCOUT -> new ScoutFactory().createUnit(x, y, logger);
            case CHARIOT -> new ChariotFactory().createUnit(x, y, logger);
            case HORSEMAN -> new HorsemanFactory().createUnit(x, y, logger);
        };
        currentUnitAmount++;

        unit.subscribe(this);
        unit.notifyObjects(new UnitEvent(EventType.CREATED, unit.getId(), 0, LocalTime.now()));

        System.out.println(unit + "has been created at " + "(" + x + "," + y + ")");

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                unit + "has been created at " + "(" + x + "," + y + ")\n" +
                "CurrentUnitAmount=" + currentUnitAmount + "; maxUnitAmount=" + maxUnitAmount));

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

            }
            case EventType.DAMAGED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been damaged.");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        "Unit with id=" + event.getUnitId() + " has been damaged. OnUnitEvent has triggered"));
            }
            case EventType.DESTROYED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been destroyed.");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        "Unit with id=" + event.getUnitId() + " has been destroyed. OnUnitEvent has triggered"));
            }
            case EventType.RESOURCES_FOUND -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has found resource.");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                        "Unit with id=" + event.getUnitId() + " has been found resource. " +
                                "OnUnitEvent has triggered"));
            }
        }
    }

    public void research() {
        if (resourceAmount < researchCost) {
            System.out.println("Not enough resources");

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                    "Not enough resources. resourceAmount < researchCost: " + resourceAmount + " < " +
                    researchCost));
            return;
        }
        resourceAmount -= researchCost;
        researchLevel += 1;

        System.out.println("Base complete research, now researchLevel=" + researchLevel);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                "Base complete research, now researchLevel=" + researchLevel + ".\n" +
                "Operation: " + (resourceAmount+researchCost) + "-" + researchCost + "=" + resourceAmount));
    }

    public void putResourceInStorage(int amount) {
        if (resourceAmount < amount) {
            System.out.println("Not enough resources. In base=" + resourceAmount);

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                    "Not enough resources for put Resource from base to storage operation.\n" +
                    "In base=" + resourceAmount));
            return;
        }
        resourceAmount -= amount;
        storageResourceAmount += amount;

        System.out.println("Put " + amount + " resources in storage. Now storage=" + storageResourceAmount);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                "Resource=" + amount + " put in Storage, now storageResourceAmount="
                        + storageResourceAmount));
    }

    public void pullResourceInStorage(int amount) {
        if (storageResourceAmount < amount) {
            System.out.println("Not enough resources. In storage=" + storageResourceAmount);

            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.BASE,
                    "Not enough resources for pull Resource from Storage operation"));
            return;
        }
        resourceAmount += amount;
        storageResourceAmount -= amount;

        System.out.println("Pull " + amount + " resources from storage. Now base=" + resourceAmount);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.BASE,
                "Resource=" + amount + " pull in Storage, now storageResourceAmount="
                        + storageResourceAmount));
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
        return new Base(x, y, currentUnitAmount, maxUnitAmount, defenseLevel, resourceAmount, storageResourceAmount,
                canResearch, researchLevel, researchCost, healCost, buildings, logger);
    }

    @Override
    public String toString() {
        return "Base, id=" + id + ", (" + x + ", " + y + ")";
    }

    public BaseData getBaseData() {
        BaseData baseData = new BaseData();

        baseData.setX(x);
        baseData.setY(y);
        baseData.setCurrentUnitAmount(currentUnitAmount);
        baseData.setMaxUnitAmount(maxUnitAmount);
        baseData.setDefenseLevel(defenseLevel);
        baseData.setResourceAmount(resourceAmount);
        baseData.setStorageResourceAmount(storageResourceAmount);
        baseData.setCanResearch(canResearch);
        baseData.setResearchLevel(researchLevel);
        baseData.setResearchCost(researchCost);
        baseData.setHealCost(healCost);
        baseData.setId(id);

        return baseData;
    }
}
